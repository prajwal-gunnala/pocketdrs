<p align="center">
  <img src="media/hero.jpg" alt="PocketDRS on a tripod at a street cricket match, showing a NO BALL review" width="100%">
</p>

<h1 align="center">PocketDRS</h1>
<p align="center"><b>The Decision Review System for street sports.</b><br>
Turn the phones players already carry into the umpire, the replay system and the scoreboard for any street game.<br>
<i>Every match deserves a review.</i></p>

<p align="center">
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
  <img src="media/screens/01-home.jpg" width="16%" alt="Home: choose a sport">
  <img src="media/screens/02-role.jpg" width="16%" alt="Choose this phone's role">
  <img src="media/screens/03-map.jpg" width="16%" alt="Map the pitch: tap the crease corners">
  <img src="media/screens/04-live.jpg" width="16%" alt="Live: NO BALL? call">
  <img src="media/screens/05-review.jpg" width="16%" alt="Review: NO BALL">
  <img src="media/screens/06-unsure.jpg" width="16%" alt="Review: UNSURE">
</p>
<p align="center"><sub>Home · Phone role · Map the pitch · Live call · Review (NO BALL) · Review (UNSURE). Design concept renders; the working demo is in <a href="app-android/">app-android/</a>.</sub></p>

## Sports

| Sport | Instant calls (geometry) | Review calls (slow-motion + confidence) |
|---|---|---|
| 🏏 **Cricket** | wide, bowled, front-foot no-ball, boundary | run-out, stumping, edge / caught behind, catches; street rule packs (one-tip-one-hand, wall out, last man batting) |
| 🏐 **Volleyball** | **invisible net** (no net needed), in / out on tapped virtual lines | net touch, block touch, double contact |
| 🏀 **Basketball** (half-court / 3x3) | made / missed, 2 vs 3 on a virtual arc, out of bounds | last touch, travelling, fouls |

Clear, objective calls are made instantly (a whistle and a spoken call on every phone). Close calls go to review, exactly how professional systems split them ([docs/02-product.md](docs/02-product.md)).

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

## Demo app — [`app-android/`](app-android/)

A basic, working Android demo of the single-phone cricket flow:

**Home → choose phone role → map the crease (tap 4 corners) → live camera with crease overlay and a front-foot call (whistle + spoken call) → record → review at 0.25× with a NO BALL / FAIR / UNSURE verdict → scoreboard.**

```bash
cd app-android
./gradlew assembleDebug          # APK: app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest      # rule-engine tests
```

Ball/foot detection in the demo is a simple frame-difference placeholder behind a `BallDetector` interface; the on-device model drops in behind the same interface. The app has **no internet permission**. Details: [app-android/README.md](app-android/README.md).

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
| [`docs/`](docs/) | Ideation, product and architecture ([PDFs](docs/pdf/)) |
| [`research/`](research/) | Sourced research: competitors, feasibility, market, officiating, multi-phone, broadcast |
| [`deck/`](deck/) | Pitch deck ([PDF](deck/DSS_Pitch_Deck.pdf)) |
| [`media/`](media/) | Hero image and app screens |

> **Status:** concept with a basic demo app; no production build yet. The docs and deck use the working name *DSS (DRS for Street Sports)*; the product name is **PocketDRS**. Hero and screen images are AI-generated design concepts. Figures are sourced in `research/`.
