# 03 · Architecture — DSS (DRS for Street Sports)

> **Status:** design for the pitch. Nothing is built or measured yet. Figures are sourced from `research/` (file named next to each); figures marked *[calc]* are arithmetic in those files, not measurements. Earlier single-phone PocketDRS design decisions that still hold are kept and marked.

## 1. Overview

```
 Caller phones (60 fps, live)      Recorder phones (240 fps)       Equipment phones
 detect ball / players / pose      high-speed segments + mic        net plane / line / boundary
            │  events (UDP)                 │ clips on request              │ events
            └──────────────────────► HUB (hotspot leader) ◄─────────────────┘
                                    clock sync · shared map · fusion · rules engine
                                    │                    │                 │
                         instant call to every phone   review package   scoreboard / TV /
                         (whistle + voice)             (multi-angle      commentary / highlights
                                                        slow-mo, track,
                                                        confidence, UNSURE)
```

Everything runs on the phones. No video is uploaded.

## 2. Why phones have roles (evidence)
- Android constrained high-speed sessions (≥ 120 fps) accept at most 2 output surfaces, both encoder or preview; there is **no ImageReader**, so no live frame analysis. Auto-exposure, white balance and focus are **forced on** [F] — `research/08-multi-phone-system.md`.
- CameraX 1.5's high-speed API takes only preview + recording [F] — `08-`.
- Consequence: live calls run on **caller** phones in a normal session; slow-mo comes from **recorder** phones. The earlier "short exposure to cut blur at 240 fps" mitigation is not possible [F] — `08-`.

## 3. Components

| Layer | Design | Evidence |
|---|---|---|
| Capture (caller) | Normal 60 fps session + ImageAnalysis, ROI crop | YOLO26n about 10 ms/frame incl. pre/post on Snapdragon 8 Elite Gen 5 (GPU 10.6 / NPU 10.1 ms) [F] — `08-` |
| Capture (recorder) | CameraX/Camera2 high-speed, segmented recording around deliveries/rallies; circular encoded buffer is custom code | No ready ring-buffer API [F] — `08-` |
| Clock sync | UDP ping protocol over local Wi-Fi + `SENSOR_INFO_TIMESTAMP_SOURCE_REALTIME` frame timestamps; resync every 1–2 min; interpolate between frames | About 60 µs across 66 phones outdoors (arXiv 2501.04886) [F]; RecSync under 1 ms on 47 devices [F/S]; libsoftwaresync is Pixel-only and archived Apr 2026 [F] — `08-` |
| Network | Hub phone LocalOnlyHotspot (or travel router); UDP for events; TCP pull of trimmed clips on request | Local Wi-Fi RTT about 2 ms typical, spikes to about 100 ms [F]; Wi-Fi Direct client-to-client about 3 Mbps with 4 phones [F]; Wi-Fi Aware may be disabled while a hotspot runs [F]; Nearby Connections publishes no figures — `08-` |
| Shared map | Taps on known geometry (stumps, net ends, rim, line corners) or a printed ChArUco mat; homography per phone; IMU bump detection triggers re-tap | ARCore Cloud Anchors need internet [F]; only phone-stereo ball figure found: 0.5 m mean static error with 2 iPhones (student project) [F]; 10–30 cm best case *[calc]* — `08-` |
| Detection / tracking | Ball: detector + physics fit (not ByteTrack alone). Players: ByteTrack. Pose: YOLO-pose / MediaPipe on trigger windows | ByteTrack-type drift 31–114 px on small fast balls [F] — `03-technical-feasibility.md`; YOLO26n-pose about 10–11.5 ms [F] — `08-` |
| Fusion | Asynchronous multi-view triangulation / physics fit on timestamped detections | Async factor-graph method [F] — `08-` |
| Rules engine | Per-sport rule packs (MCC 2026 Laws, FIVB, FIBA 3x3 + street presets); explicit geometric tests; outputs instant call or review package | Rule sources — `05-`, `06-`, `07-` |
| Instant call | Hub broadcasts event; every phone plays a pre-recorded clip with Android low-latency audio | Sensor-to-app about 24 ms [S]; detection about 10 ms [F]; network 2–100 ms [F]; audio ≤ 45 ms [F]; **total about 80–200 ms [calc], not measured end to end** — `08-` |
| Review | Time-aligned multi-angle 240 fps playback, overlay track, confidence band, umpire's-call zone, UNSURE | Mixed-phone 240 fps fused post hoc in a badminton rig [F] — `08-` |
| Commentary / voice | Templates from events → on-device TTS (recorded clips for fixed calls; AI4Bharat VITS-Rasa-13 via sherpa-onnx); optional 1–2B on-device LLM for colour from JSON | VITS-Rasa-13: 13 languages, about 150 MB, CC-BY-4.0 [F]; Gemma-4-E2B 52 tok/s, Llama 3.2 1B about 50 tok/s on recent phones [F]; LLM factual errors cut 65–69% with JSON input [F] — `09-` |
| Voice "review" | On-device keyword spotting **plus a button on every phone** | One small KWS model about 26% at −10 dB babble [S]; no Indian-English/Hindi crowd benchmark found — `09-` |
| TV | USB-C display out where supported; else cast receiver app | iQOO 16 video out not listed [F/S]; Chromecast mirroring about 100–300 ms [S] — `08-`, `10-` |

## 4. Decision logic (design)

### 4.1 Cricket
- **Wide:** ball line at the batter vs the batter's position at delivery (pose). The Law sets no distance; IPL moves the guideline with the batter [F] — `05-`.
- **Front-foot no-ball, run-out** (kept from PocketDRS): landing-frame / bail-break-frame tests against the tapped crease line. MCC 2026 "complete control" applies to the ball being held for run-outs and stumpings [F] — `05-`.
- **Waist-high no-ball:** ball height at the popping crease vs the batter's recorded waist height — the IPL Hawk-Eye method [F] — `05-`.
- **Edge:** keeper's-end recorder microphone classifies bat vs pad (97.5% on 40 clips in Rock et al. 2013, leather ball, stump microphone [F]); sound takes about 58 ms over 20 m *[calc]*, so the nearest phone listens and per-phone audio latency is modelled — `05-`.
- **Boundary:** boundary phone looking along the line; ball-crossing and bounce tests. No papers found [F/S] — `05-`.
- **LBW review:** 3D track from pitch phones → bounce frame (vertical reversal) → impact frame → bat-first check (audio + track) → physics fit from post-bounce segment → predicted path → confidence band and umpire's-call zone. Pro reference: ECB DRS 2026 umpire's call and distance limits [F]. No published phone LBW accuracy [F]; tape/tennis-ball bounce not studied [F, journalistic only] — `05-`. Review only; can be switched off.

### 4.2 Volleyball
- **Invisible net:** phone level at net height in the net plane; ball above the gyroscope horizon at the plane-crossing time = over. Crossing height interpolated from a fitted path because the ball moves 0.4–1.25 m per frame at 30–60 fps *[derived]*. Each phone judges its near half; level fine-tuned by sighting the opposite phone; OIS/EIS off — `06-`.
- **Antenna:** two in-plane phones can't localise along the net at net height *[derived]*; a third view is required — `06-`.
- **Net touch (real net):** accelerometer event + camera attribution (ball contact legal, FIVB 10.2 [F]).
- **In/out:** tapped virtual lines; landing point from the track.

### 4.3 Basketball
- **Make/miss** (kept from PocketDRS): ball passes down through the tapped rim zone.
- **2 vs 3 / clear-the-ball:** ankle pose projected through the court homography vs the virtual arc. FIBA 3x3: behind the arc = neither foot inside or on it [F] — `07-`.
- **Shot clock:** reset on rim touch; 12 s in 3x3 [F] — `07-`.
- **Out of bounds:** ball bounce outside the virtual line (instant); last touch (review).
- **Travelling / double dribble / fouls / goaltending:** review only. The open-source travel detector flags 2+ steps without a dribble using fixed pixel thresholds, which would flag legal layups [F, code read]; no labelled travel/gather dataset found — `07-`.

## 5. Risks and mitigations

| Risk | Evidence | Mitigation (design) |
|---|---|---|
| Shared map on unmarked streets | 0.5 m in the only phone-stereo test [F] | Stumps / net / rim anchors, ChArUco mat, measured taps, UNSURE |
| Heat over 60–90 min | NPU stayed under throttle in a 15-min lab test while CPU throttled [F]; no long study found; phones rated to about 35 °C ambient [S] — `08-` | NPU inference, record only around events, rotate roles |
| Dusk at 240 fps | About 3 stops less light than 30 fps *[calc]* — `08-` | Fall back to 60–120 fps, lower confidence |
| iQOO 16 access | 1080p 240 fps listed [S]; third-party high-speed access not found; India launch reported 7 Jan 2027 [S] — `08-` | Check on day 1 of the finale; prototype on any Android with high-speed support |
| Voice review in noise | See §3 | Button fallback |
| Phones hit by the ball | Only pro stump-cam housings found [S] — `05-` | Positions out of the line of fire |
| Privacy | DPDP s.3(c)(i) personal/domestic exclusion [F]; Rules core from about May 2027 [S]; minors need verifiable parental consent [F] — `08-` | On-device only, no upload, auto-delete |

## 6. Open questions to verify before the build
- iQOO 16: third-party CameraX high-speed support, NPU delegate, USB-C video out.
- End-to-end instant-call latency on real phones.
- Shared-map accuracy on a street with tapped anchors.
- Invisible-net error at 5 m and 10 m.
- Thermal behaviour over 60–90 min outdoors.
