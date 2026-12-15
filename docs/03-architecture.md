# 03 · Architecture — PocketDRS

> Status: design for the pitch. Figures marked *target* are to be measured on device.
> Evidence for each choice: `research/03-technical-feasibility.md`.

## 1. Overview

```
┌──────────┐   ┌──────────┐   ┌────────────────┐   ┌──────────────┐   ┌──────────┐
│ Capture  │ → │   Map    │ → │ Detect + Track │ → │ Rules Engine │ → │ Verdict  │
│ 120–240  │   │ crease / │   │ YOLO nano      │   │ decisive     │   │ replay + │
│ fps clip │   │ court    │   │ ball: physics  │   │ frame, line  │   │ overlay, │
│ buffer   │   │ model    │   │ MediaPipe Pose │   │ geometry,    │   │ phone/TV │
└──────────┘   └──────────┘   └────────────────┘   │ confidence   │   └──────────┘
                                                    └──────────────┘
        optional 2nd phone ── Wi-Fi hotspot, software clock sync (libsoftwaresync-style) ──┘
```

Everything runs **on the phone**. No video is uploaded.

## 2. Components

| Layer | Responsibility | Technology |
|---|---|---|
| Capture | High-speed recording into a rolling buffer (last ~5–8 s); normal-rate preview | Kotlin, **CameraX 1.5 high-speed API** (experimental; check `Recorder.getHighSpeedVideoCapabilities()`), Camera2 fallback |
| Map | User taps crease ends / rim / court corners; builds a line or homography model; stability check via IMU | OpenCV (`findHomography`), phone gyroscope |
| Detect | Ball, stumps, bails, bat, rim, backboard | **Ultralytics YOLO nano**, exported with `format="litert"`, INT8, GPU/NPU delegate |
| Track | Ball: per-frame detection + physics/trajectory fitting (TrackNet-style heatmap model as upgrade). Players: ID tracking | Ball: detection + ballistic/Kalman fit, **TrackNet-style** model later. Players: **ByteTrack**. (Research: Kalman/ByteTrack drift 31–114 px on small fast balls, so not used alone for the ball.) |
| Pose | Feet, ankles, hands for no-ball, grounding, travelling | **MediaPipe Pose Landmarker** (33 landmarks + visibility) |
| Rules engine | Sport-specific event detection and decisions | Kotlin; explicit, explainable rules |
| Verdict UI | Replay scrubber, overlay, verdict, confidence, share | Jetpack Compose; MediaCodec for clip export |
| TV (optional) | Show replays on a venue screen | HDMI via Presentation API if the phone supports video out; else Android TV companion app over Wi-Fi |
| Multi-phone (roadmap/stretch) | Clock sync, shared calibration, fusion | Leader/client over Wi-Fi hotspot with software sync — Google Research's **libsoftwaresync** reports < 250 µs (well under one 240 fps frame = 4.17 ms); OpenCV ChArUco calibration; triangulation |

## 3. Key design decisions

1. **Record, then analyse.** CameraX high-speed sessions keep the preview at ~30 fps while the video stream records at 120/240 fps, and live frame access (ImageReader) is reported as unsupported in high-speed sessions. We therefore decode and analyse the stored high-fps clip **after an appeal** rather than live. This fits the review workflow and avoids real-time limits.
2. **Region of interest.** We crop around the stumps / crease or rim before detection, so small balls cover more pixels and inference is faster.
3. **Rules decide, models only perceive.** Every verdict is traceable to a frame and a geometric test. No LLM in the decision path.
4. **Confidence gating.** Low landmark visibility, motion blur, occlusion or a moved tripod → **UNSURE**.
5. **Single phone first.** The second phone is optional and used for occlusion, never required for MVP calls.

## 4. Decision logic

### 4.1 Cricket — setup
Phone side-on, square to the popping crease (square-leg position). Two taps define the crease line in image space. Because the camera is aligned with the crease, the crease is a near-straight line and "behind the line" becomes a side-of-line test.

### 4.2 Front-foot no-ball
1. Track the bowler's front-foot landmarks (heel, foot index) through the delivery stride.
2. **Landing frame** = first frame where the foot's downward velocity drops to ~0 after descent.
3. Legal if **any part of the foot** (heel landmark / foot box) is behind the crease line at landing.
4. Confidence from landmark visibility, number of frames around landing and distance to the line.

### 4.3 Run-out / stumping
1. **Bail-break frame t\*** — first frame where the bail box moves off the stumps (detector + frame differencing inside the stumps ROI).
2. At t\*: is the bat tip (bat detector) or the batter's foot (pose) **grounded behind** the line?
3. Grounded = contact with the ground plane near the crease line (vertical position + low velocity).
4. Output the decisive frame with overlay.

### 4.4 Basketball — make / miss
1. Map the rim ellipse from the user's tap + rim detector.
2. Track the ball; **MADE** if the ball centre passes **downward through the rim zone** (above → inside → below, within the rim width). Handles net occlusion by checking re-appearance below the rim with downward velocity.
3. Shot location: shooter's feet (pose) projected onto the court map via homography → shot chart.

### 4.5 Travelling (and double dribble — stretch)
1. Ball state per frame: *held* (ball near both/one hand, not bouncing) vs *dribbling* (ball bounces, separated from hands).
2. Count pivot-foot steps (ankle landmarks: lift + replant) while the ball is held; > allowed steps → TRAVEL.
3. Double dribble: dribble → two-hand hold → dribble again.

## 5. Performance targets (to be measured)

| Metric | Target |
|---|---|
| Appeal → verdict | < 10 s |
| Detector speed (YOLO nano INT8, phone GPU) | ~10 ms / frame (Ultralytics reports ~9–11 ms for YOLO26n on a recent Android GPU) |
| Pose landmarker | measure on device (no official Android fps figure) |
| Capture | 120–240 fps where supported; fall back to 60 fps with lower confidence |

## 6. Data and models
- Start from public datasets (cricket ball, stumps, bat, basketball, rim) — see `research/03-technical-feasibility.md` for candidates and licences.
- Fine-tune YOLO nano; augment for motion blur, low light, tennis/rubber balls (gully cricket uses tennis balls).
- Collect our own labelled clips at local turfs and courts.

## 7. Risks and mitigations

| Risk | Mitigation |
|---|---|
| Motion blur on fast deliveries | High fps, short exposure in daylight, ROI crop |
| Phone doesn't support 240 fps | Runtime capability check; 120/60 fps fallback with lower confidence |
| Occlusion (umpire, players) | Second phone; UNSURE when hidden |
| Tripod bumped after mapping | IMU stability check; ask to re-map |
| Lighting (evening turfs) | Exposure control; UNSURE threshold |
| No USB-C video out on phone | Android TV companion app over Wi-Fi |
| Mistaken verdicts hurt trust | Always show the frame + line; human confirms |

## 8. What's possible today and what isn't (evidence)

From `research/03-technical-feasibility.md`. 🟢 = evidence it works · 🟡 = plausible, unproven at our accuracy · 🔴 = no evidence it works on a phone today.

| Capability | Status | Evidence / why |
|---|---|---|
| Slow-mo replay from a phone | 🟢 | CameraX 1.5 supports high-speed recording and slow-motion output directly |
| Basketball make/miss | 🟢/🟡 | Shipping phone apps already do it (HomeCourt, SportsVisio); rim/ball datasets exist |
| Crease/court mapping from taps | 🟡 | Standard homography; depends on a stable tripod — no published test found |
| Front-foot no-ball | 🟡 | One self-reported paper (0.98 accuracy) and one hobby prototype; foot vs painted line is a near-pixel decision at distance |
| Run-out | 🟡 | Classical-vision prototypes exist; ground-contact timing is the hard part; 240 fps helps |
| YOLO nano INT8 on device | 🟡 | Flagship NPUs run in low milliseconds; mid-range chips 75–355 ms/frame — fine for record-then-analyse, not for live |
| MediaPipe Pose for feet | 🟡 | No modern Android latency figures; small, blurred feet at distance untested |
| High-speed capture (120/240 fps) | 🟡 | API is experimental and device-dependent; preview stays ~30 fps; live frame access reported unsupported |
| Second-phone sync | 🟡 | < 250 µs reported on Pixel 2/3 (libsoftwaresync); untested with high-speed sessions |
| Stumping | 🟡/🔴 | No paper found; keeper and batter often occlude the foot |
| Ball tracking with ByteTrack alone | 🔴 | Kalman-based trackers drifted 31–114 px on a fast small ball in a published study → we use detection + physics fit |
| Travelling / double dribble | 🔴 | No shipping product, public dataset or validated paper found |
| LBW / 3D ball path from phones | 🔴 | No evidence of phone-based accuracy sufficient for LBW (Fulltrack runs it on servers) |

**Bottom line:** a record-then-analyse **review assistant** with confidence and UNSURE is buildable. Binding, verdict-grade accuracy is not proven by anything we found — so PocketDRS assists the human umpire and never claims to replace one.

## 9. Open questions to verify before the build
- iQOO 16: high-speed (240 fps) support via CameraX, USB-C video-out support, NPU delegate availability.
- Real on-device speed of Pose Landmarker and YOLO nano on the target phone.
- Best public dataset licences for commercial use.
