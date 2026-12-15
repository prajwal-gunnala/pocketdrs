<p align="center">
  <img src="media/hero.jpg" alt="PocketDRS on a tripod at a street cricket match, showing a NO BALL review" width="100%">
</p>

<h1 align="center">PocketDRS</h1>
<p align="center"><b>The Decision Review System for street sports.</b><br>
Turn the phones players already carry into the umpire, the replay system and the scoreboard for any street game.<br>
<i>Every match deserves a review.</i></p>

<p align="center">
  <a href="https://github.com/prajwal-gunnala/pocketdrs/actions/workflows/android.yml"><img alt="Android demo build" src="https://github.com/prajwal-gunnala/pocketdrs/actions/workflows/android.yml/badge.svg"></a>
  <img alt="status" src="https://img.shields.io/badge/status-concept%20%2B%20demo%20app-0D9488">
  <img alt="platform" src="https://img.shields.io/badge/platform-Android-0F172A">
  <img alt="offline" src="https://img.shields.io/badge/works-offline-0D9488">
  <img alt="privacy" src="https://img.shields.io/badge/video-never%20leaves%20the%20phone-EA580C">
</p>

---

## The problem

Every street match has that one call: **out, or not out?** There is no neutral umpire, no replay, and the call usually goes to whoever shouts the loudest, or whoever owns the ball.

- **Grassroots sport is huge and informal.** CricHeroes alone recorded **4.87 million matches** and **12.4 million active players** in 2025, and tennis-ball matches outnumbered leather-ball matches about 2.5 : 1 ([research/04](research/04-market-data.md)).
- **Pro review technology is out of reach.** DRS / Hawk-Eye is estimated at **≈ ₹9–13 lakh per match day** in Indian domestic cricket ([research/04](research/04-market-data.md)).
- **Street rules bend to avoid arguments.** Gully guides say LBW is "almost always removed" because there is no neutral umpire ([research/05](research/05-cricket-officiating.md)). Village volleyball is played with rope nets and no lines; 3x3 basketball courts are "adapted to the available space" ([research/06](research/06-volleyball.md), [research/07](research/07-basketball.md)).

## The idea

**PocketDRS** puts a phone on a tripod beside the game and turns it into a fair, explainable decision system.

| | |
|---|---|
| **1 · Map once** | Put the phone on a tripod and tap the crease, net or line corners once. The app builds a map of the field. |
| **2 · Track** | The phone tracks the ball and the players **on the device itself**. |
| **3 · Call** | Ask for a review and the call comes back in seconds, with a slow-motion replay, the decisive frame and a confidence score. |
| **4 · Be honest** | If the view is blocked or the confidence is low, it doesn't guess. It says **UNSURE**, and the players decide. |
| **More phones** | Add phones for more angles. They connect offline and work together as **one system**. |
| **Offline & private** | No internet, no servers. **Your video never leaves your phone.** |

## The app

<p align="center">
  <img src="media/screens/03-map.jpg" width="30%" alt="Map the pitch: tap the 4 crease corners">
  &nbsp;
  <img src="media/screens/05-review.jpg" width="30%" alt="Review: NO BALL with slow-motion replay">
  &nbsp;
  <img src="media/screens/06-unsure.jpg" width="30%" alt="Review: UNSURE when the view is blocked">
</p>
<p align="center"><sub><b>Map the pitch</b> · <b>Review: NO BALL</b> · <b>Review: UNSURE</b> — design concept screens; the working demo is in <a href="app-android/">app-android/</a>.</sub></p>

## Sports

| Sport | Instant calls (geometry) | Review calls (slow-motion + confidence) |
|---|---|---|
| 🏏 **Cricket** | wide, bowled, front-foot no-ball, boundary | run-out, stumping, edge / caught behind, catches; street rule packs (one-tip-one-hand, wall out, last man batting) |
| 🏐 **Volleyball** | **invisible net** (no net needed), in / out on tapped virtual lines | net touch, block touch, double contact |
| 🏀 **Basketball** (half-court / 3x3) | made / missed, 2 vs 3 on a virtual arc, out of bounds | last touch, travelling, fouls |

Clear, objective calls are made instantly (a whistle and a spoken call on every phone). Close calls go to review, exactly how professional systems split them ([docs/02-product.md](docs/02-product.md)).

**Maturity:** the **front-foot no-ball** is in the demo app, with a placeholder detector. Make/miss, run-out, in/out and the invisible net are designed and sourced. Edges, catches, travelling and fouls are **research-stage**: no phone dataset exists yet ([docs/04-technical-review.md](docs/04-technical-review.md) §2).

## How it works

```mermaid
flowchart LR
  A[Caller phone<br/>live tracking] -- events --> H((Hub phone<br/>offline hotspot))
  B[Recorder phone<br/>slow-motion clips] -- clips on request --> H
  C[Line / net phone] -- events --> H
  H --> D[Instant call<br/>whistle + voice on every phone]
  H --> E[Review package<br/>multi-angle replay · track · confidence · UNSURE]
  H --> F[Scoreboard]
```

- **Roles:** each phone takes one job (caller, recorder, hub, line/net), because a phone can't run live analysis and high-speed recording in the same camera session ([docs/03-architecture.md](docs/03-architecture.md) §2).
- **Shared map:** taps on known geometry (stumps, net ends, rim, line corners) give each phone a homography into one field map.
- **Decision logic:** per-sport rule packs (MCC Laws, FIVB, FIBA 3x3 + street presets) run explicit geometric tests and return a call, a review package, or UNSURE.
- **Sync:** phones connect over a local hotspot; frame timestamps are aligned with a UDP clock-sync protocol.

| Layer | Stack |
|---|---|
| App | Kotlin · Jetpack Compose · CameraX · Media3 |
| Vision (planned) | on-device detector (YOLO-class, NPU) + physics fit for the ball, pose for feet |
| Network | LocalOnlyHotspot · UDP events · TCP clip pull |
| Voice | pre-recorded calls + on-device TTS for commentary |

### The review pipeline (one phone, no-ball)

```mermaid
sequenceDiagram
  participant Cam as Camera (240 fps)
  participant Buf as Rolling clip buffer
  participant AI as On-device model (NPU)
  participant Rule as Rule engine
  participant UI as Review screen
  Cam->>Buf: record continuously (preview stays at 30 fps)
  Note over Buf: player taps REVIEW
  Buf->>AI: landing window (~0.5 s = 120 frames)
  AI->>Rule: heel + toe points per frame, ball track
  Rule->>Rule: landing frame → any part of the foot behind the crease?
  Rule->>UI: NO BALL / FAIR / UNSURE + confidence + decisive frame
  UI->>UI: 0.25× replay with the crease line and foot points drawn on it
```

## Why it is built for a phone

PocketDRS uses the hardware a flagship phone has and a laptop or web app doesn't:

| Phone capability | What PocketDRS uses it for |
|---|---|
| **High-speed camera** (120/240 fps; iQOO 16 lists 1080p 240 fps) | At 130 km/h a ball moves **15 cm per frame at 240 fps** vs 60 cm at 60 fps [calc]. Slow-mo is what makes a review possible. |
| **NPU** (on-device AI) | YOLO26n runs in about **10 ms per frame** including pre/post on a Snapdragon 8 Elite Gen 5 phone ([research/08](research/08-multi-phone-system.md)). Nothing goes to a server. |
| **Camera constraints** | High-speed sessions give no live frames (preview + encoder only), so the design is **record-then-analyse**, and live calls come from a second "caller" phone ([docs/03-architecture.md](docs/03-architecture.md) §2). |
| **Wi-Fi hotspot, no internet** | Phones form a local network. UDP clock sync reaches about **60 µs** across 66 phones (arXiv 2501.04886), far inside one 4.17 ms frame at 240 fps. |
| **Low-latency audio + TTS** | A whistle and a spoken call on every phone, about 80–200 ms end to end [calc, not yet measured]. |
| **IMU** | Detects a bumped tripod, then asks for the lines to be re-tapped. |
| **Mic** | Edge detection (bat vs pad) on the keeper's-end phone (research stage). |

## Performance budget

Design targets from sourced figures. Not yet measured on an iQOO 16; see [docs/04-technical-review.md](docs/04-technical-review.md) §4.

| Stage | Budget |
|---|---|
| Detector per frame (YOLO nano, flagship NPU/GPU) | ≈ 10 ms incl. pre/post |
| Live caller at 60 fps | 16.7 ms per frame, so it fits |
| Instant call (detect → network → audio) | ≈ 80–200 ms |
| Review of the landing window (120 frames at 240 fps) | ≈ 1.2 s analysis |
| Review of a full 2 s clip (480 frames) | ≈ 4.8 s; **target < 10 s** |

## No-ball geometry

- **The Law** (MCC 21.5.2): the delivery is fair if **some part** of the front foot, grounded or raised, lands behind the popping crease. A foot that lands behind and slides over is still fair.
- **The engine** (`RuleEngine.judgeFoot`): finds the **landing frame**, then calls NO BALL only if **every** foot point is beyond the tapped line. It returns **UNSURE** if the foot is hidden or confidence is under 0.6.
- **Placement:** the phone sits **on the extension of the crease line, low and square to it**, as broadcast no-ball cameras do. From that angle the 3D line becomes one 2D line in the image, and a raised foot can't appear to cross it (parallax).

## What's proven and what isn't

| | Status | Evidence |
|---|---|---|
| 240 fps capture on Android (CameraX 1.5) | 🟡 API exists, experimental, device-dependent | [research/03](research/03-technical-feasibility.md) |
| YOLO-nano detection on a flagship NPU in ~10 ms | 🟢 published benchmarks | [research/08](research/08-multi-phone-system.md) |
| Front-foot / run-out geometry from one in-line camera | 🟡 classical prototypes exist; no phone accuracy figure yet | [research/03](research/03-technical-feasibility.md) |
| Phone-to-phone sync well under one frame | 🟢 ≈ 60 µs reported (66 phones) | [research/08](research/08-multi-phone-system.md) |
| Tracking a small fast ball with ByteTrack alone | 🔴 31–114 px drift reported, so we use detection + physics fit | [research/03](research/03-technical-feasibility.md) |
| Edge detection from a phone mic | 🔴 only pro stump-mic data (40 clips) | [research/05](research/05-cricket-officiating.md) |
| Travelling / fouls from video | 🔴 no labelled dataset | [research/07](research/07-basketball.md) |

## Demo app — [`app-android/`](app-android/)

A basic, working Android demo of the single-phone cricket flow:

**Home → choose phone role → map the crease (tap 4 corners) → live camera with crease overlay and a front-foot call (whistle + spoken call) → record → review at 0.25× with a NO BALL / FAIR / UNSURE verdict → scoreboard.**

```bash
cd app-android
./gradlew assembleDebug          # APK: app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest      # rule-engine tests
```

Ball/foot detection in the demo is a simple frame-difference placeholder behind a `BallDetector` interface; the on-device model drops in behind the same interface. The app has **no internet permission**. Details: [app-android/README.md](app-android/README.md).

```mermaid
flowchart LR
  UI[ui/ · Compose screens] --> VM[AppViewModel]
  UI --> CAM[camera/ · CameraX preview, analysis, recorder]
  CAM -- luma frames --> DET[detection/ · BallDetector<br/>MotionDiffDetector now · LiteRT model next]
  DET -- points --> RULE[decision/ · RuleEngine<br/>unit-tested]
  VM --> RULE
  VM --> CAL[calibration/ · crease points]
  RULE --> AUD[audio/ · whistle + TTS]
```

| | |
|---|---|
| Build | AGP 8.7.3 · Gradle 8.9 · Kotlin 2.0.21 · compile/target SDK 35 · min SDK 26 |
| Tests | 8 rule-engine unit tests, including the whole-foot Law 21.5.2 cases; run on every push by [CI](.github/workflows/android.yml), which also uploads the debug APK |
| Known gaps | Placeholder detector; review verdict not yet tied to the recorded clip; 30 fps recording. Fix list: [docs/04-technical-review.md](docs/04-technical-review.md) §3 |

## Principles

1. **Explainable** — show the decisive frame, the track and the line, not just a verdict.
2. **Honest** — show the confidence; say **UNSURE** when the cameras can't see.
3. **On-device** — video never leaves the phones; works offline.
4. **Assist, don't replace** — review calls give evidence; the players make the final call.

## Roadmap

- [x] Product definition, architecture and research ([docs/](docs/), [research/](research/))
- [x] Demo app: single-phone cricket flow (map, live call, slow-motion review, UNSURE)
- [ ] On-device ball and foot detection model
- [ ] Multi-phone hub: offline sync, multi-angle review
- [ ] Volleyball invisible net and basketball make/miss
- [ ] Commentary in Indian languages, highlights

## Repository

| Path | What |
|---|---|
| [`app-android/`](app-android/) | The demo Android app (Kotlin, Compose, CameraX) |
| [`docs/`](docs/) | Ideation, product, architecture and the [technical review](docs/04-technical-review.md) ([PDFs](docs/pdf/)) |
| [`.github/workflows/`](.github/workflows/) | CI: builds the APK and runs the tests |
| [`research/`](research/) | Sourced research: competitors, feasibility, market, officiating, multi-phone, broadcast |
| [`deck/`](deck/) | Pitch deck ([PDF](deck/DSS_Pitch_Deck.pdf)) |
| [`media/`](media/) | Hero image and app screens |

> **Status:** concept with a basic demo app; no production build yet. The docs and deck use the working name *DSS (DRS for Street Sports)*; the product name is **PocketDRS**. Hero and screen images are AI-generated design concepts. Figures are sourced in `research/`.
