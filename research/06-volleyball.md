# DSS ("DRS for Street Sports"): volleyball research

Research date: 2026-12-15. Fills gaps left by `pocketdrs/research/02-basketball-and-multisport-competitors.md` and `03-technical-feasibility.md`, and does not repeat them. Those files already cover: eyes3 / Balltime / FairPlay at listing level, TrackNet, ByteTrack drift, YOLO-on-phone latency, CameraX high-speed limits, multi-phone sync, and casting latency.

Tags: **[F]** = read on a fetched page or PDF. **[S]** = search-result snippet only. **[SELF]** = claim by the company or project itself. **[DERIVED]** = my own arithmetic or geometry from tagged inputs (no source makes the claim). "Not found" means I searched and found nothing. It does not prove absence.

Limitation: the shared web-search budget ran out near the end (about 45 queries were mine). I did not run the last planned novelty query ("play volleyball without a net app"). Google Patents full-text search was not run either. The novelty verdict is therefore "not found after a reasonable search", not "proven novel".

---

## Summary

1. **Pro volleyball already automates in/out, not net calls.** FIVB VNL used an automated in/out system from 2024, including "automated detection of the ball both in and beyond the antenna's space" [F]. Bolt6 is the automated ball-tracking provider, working with Hawk-Eye (video officiating) at Paris 2024 [F]. Under the 2026 FIVB rules, the in/out challenge exists "ONLY in the absence of an automated system" [F]. Net touch, block touch, four hits and double contact still go to **human video review** [F].
2. **Ball touching the net is legal, serve included** (FIVB Rule 10.2: "While crossing the net, the ball may touch it.") [F]. So in real-net mode, a vibration spike from the ball is not a fault. Only a **player** touching the net between the antennae during play is a fault (Rule 11.3.1) [F]. The real-net feature must tell ball contact from player contact, and nothing found does that automatically.
3. **The "invisible net" geometry is sound and textbook.** For a level camera at height y_c, image offset from the horizon is v̂ = (y_c − y)·f/z, so every point at camera height lies on the horizon whatever its depth (Hoiem, Efros, Hebert) [F]. Phone pitch/roll error when static is a median RMSE of 0.9° / 0.6° (Elias & Maas 2020) [F]. That gives about 5-8 cm height error at 5 m and 10-16 cm at 10 m [DERIVED]. Volleyball diameter is about 21 cm [F/DERIVED].
4. **Novelty:** the general idea of a "virtual net that alarms when the ball fails to clear" is **not new**. A laser-scanned "virtual tennis net" patent (US7771295, filed 2008, lapsed 2018) does exactly that with lasers and a photodetector [F]. A Devpost project, "Goodminton", claims a virtual badminton net [S]. **Not found:** any product, paper, patent or app that uses a phone's IMU horizon at net height (no physical net) to judge clearance, or any multi-phone offline volleyball officiating system. Claim "first phone-based invisible net we could find", not "first virtual net".
5. **Hardest calls on a phone:** player-vs-ball net touch, block touch, double contact/catch, and antenna/crossing-space side limits. Easiest: score/rotation, a no-net clearance alarm with the camera's horizon at net height, and in/out with a fixed camera over clear lines.
6. **India:** Prime Volleyball League Season 4 (Oct 2025) self-reports 239 M views, 88.2 M of them live TV [S][SELF]. The Isha Gramotsavam rural festival 2025 drew about 5,472 teams from 35,000+ villages, about 63,000 participants across all sports; men's volleyball is its men's sport [S]. "Shooting ball" is a separate Indian sport with its own federation; it uses a net (8'2" at the ends, 7'6" for women per a state association) [F]. No national participation figure for volleyball was found.

---

## 1. Ball detection and tracking for volleyball

### 1.1 Datasets and models

| Item | What it is | Key figures | Licence | Tag |
|---|---|---|---|---|
| VolleyVision (github.com/shukkkur/VolleyVision) | Ball detection, action detection, player detection, court segmentation | Ball set "25k images", deduplicated to 19k. YOLOv7-tiny mAP50 74.1%, P 86.4%, R 65.8%. Roboflow model mAP50 92.3%, P 94.7%, R 86.1% (slower). Ball tracker: DaSiamRPN (OpenCV). Action model YOLOv8m on 14k images, 5 classes (block, defense, serve, set, spike), mAP50 92.31%. Court seg 97.2% mIoU, "neither robust nor fast" (author). No FPS reported. | **Conflict**: sidebar AGPL-3.0, README CC BY-NC-ND 4.0 (non-commercial, no derivatives) | [F] |
| WASB (Tarashima et al., BMVC 2023, arXiv 2311.05237) | Sports-ball detection and tracking baseline across 5 sports, volleyball included | Volleyball set: clips from Ibrahim et al. 2016 plus ball labels from Perez et al. 2022. Train 39 games / 3,493 clips / 143,213 frames; test 16 games / 1,337 clips / 54,817 frames; 1280×720. F1 / AP at 4 px: TrackNetV2 83.6 / 72.3, MonoTrack 85.1 / 72.1, **WASB 88.0 / 83.2**. "In 3.7% (178/4,830) of video clips any ball does not appear." Predicts at most one ball per frame. | Code at github.com/nttcom/WASB-SBDT (licence not checked) | [F] |
| Ibrahim et al. "Volleyball" dataset (CVPR 2016) | Group activity benchmark from broadcast video | 55 videos, 4,830 labelled frames (3,493 train / 1,337 test), 9 player actions (setting, digging, falling, jumping, blocking, moving, spiking, waiting, standing) | not checked | [S] |
| VNL-STES (CVPR Workshops 2025) | Spatio-temporal event spotting in VNL broadcast | 8 full games, 1,028 rally clips, 6,137 events; classes Serve, Receive, Set, Spike, Block, Score. Temporal mTAP@0-4F 68.44, spatial mAP 80.21 | licence not stated | [F] |
| volley-ref-ai (huggingface.co/Davidsv/volley-ref-ai) | Hobby "AI volleyball referee" for in/out | YOLOv11n-pose court keypoints (14 points, 495 images; "99% box mAP@50, 29% pose mAP@50"). YOLOv11s ball (1,091 images, 98.8% mAP@50). Trained mainly on indoor footage. "Court detection requires visible court lines." No FPS. | MIT | [F] |
| Roboflow Universe volleyball sets (several, e.g. aivolleyballref/volleyball_detection, daniel-eqnnu ball set) | Ball / action boxes | Sizes not seen; one CC BY 4.0 | varies | [S] |
| Spatiotemporal Volleyball Activity (Graz ICG), MultiSports | Action datasets referenced by VolleyVision | sizes not given | not given | [F] (mention only) |

**Gap:** every volleyball set found is indoor or broadcast, or of unknown origin. No dataset of Indian outdoor, village or rope-net volleyball was found. One exception may be the Kumari et al. 2022 "outdoor volleyball" paper (section 6), whose data I could not see.

### 1.2 Multi-camera and 3D trajectory work

- **NHK, Takahashi et al., ICPR 2016** [F]. Four fixed 1920×1080 cameras at 30 fps around a court with semi-pro players. 3D position comes from camera pairs (six pairs) and is shared back to each camera's tracker with a particle filter. Tracking success: **96.7%** with sharing vs **79.8%** for independent per-camera tracking. The failures came from one camera where "the ball was frequently hidden by players". Mean 3D error **21.8 cm**, about one ball diameter. Calibration used homographies from more than 4 landmarks such as net edge points. Useful as a benchmark: four cameras at 30 fps give ball-sized 3D error.
- **Kurowski et al., Opto-Electronics Review 2018** [F]. Aim: detect **block touches** and impact points to support referees. One camera at 2.5 m height, 5 m from the sideline, seeing half the court; **180 fps**, 1920×1080, exposure 0.7 ms. Max recorded ball speed was 130 km/h, which gives 2.5 cm blur (12% of diameter) and up to 20 cm (one ball diameter) between frames. Accuracy 0.57 px; 99.8% of ball positions found in 2,000 test frames; 25.4 ms per frame offline. Block touch is detected when 5 of the next 6 positions deviate from a polynomial fitted to 7 prior positions. Background subtraction suffers from sports-hall light flicker, so they added a light-change model.
- Chen et al. 2011: 3D volleyball trajectory from **one** fixed camera behind the court [S].
- Miyata & Saito, CVPR-W 2017: ball 3D trajectory from multiple **uncalibrated, unsynchronised** cameras [S]. Relevant to ad-hoc phones.
- arXiv 2506.05763: 3D bouncing-ball motion from multi-view 2D tracks, trained on simulation [S].

### 1.3 Ball speeds and rally facts

| Metric | Value | Source |
|---|---|---|
| Men VNL 2025 average serve | **88.1 km/h** (24.5 m/s) | FIVB VNL 2025 Technical Report [F] |
| Men VNL fastest serve | 144.7 km/h (2024), 135.2 km/h (2025) | same [F] |
| Women VNL fastest serve | 118.4 (2024), 114.6 (2025); average about 69 km/h | same [F] |
| Highest spike reach | men 3.50 m, women 3.15 m (2025) | same [F] |
| Average rally duration | men 4.75 s, women 6.20 s (2025) | same [F] |
| Contacts per rally | men 5.36, women 6.5 (2025) | same [F] |
| Net crossings per rally | men 1.93, women 2.38 | same [F] |
| Ball in play share of match time | men 12.2%, women 16.1% (2025) | same [F] |
| Elite men's spike | about 100.9 vs 90.4 km/h (two groups, radar) | Belgian study [S] |
| Women's first-division spike | about 71 km/h | Spanish study [S] |
| Cadet serves | mean 79.4 km/h, max 105.9 | Czech study [S] |
| Max ball speed in a hall test | 130 km/h | Kurowski 2018 [F] |
| Village / amateur Indian ball speeds | **not found** | |

Ball travel per frame [DERIVED]: at 88 km/h, 0.81 m at 30 fps, 0.41 m at 60 fps, 0.20 m at 120 fps. At 135 km/h, 1.25 m at 30 fps and 0.63 m at 60 fps. One volleyball diameter is 20.7-21.3 cm (circumference 65-67 cm, FIVB Rules) [F]. So at 30-60 fps the net-plane crossing falls between frames, and the crossing height must be **interpolated** from a fitted trajectory, not read off one frame.

### 1.4 Ball leaving the frame, and occlusion

- No paper found that **quantifies how often a volleyball leaves a camera's frame**. WASB reports 3.7% of broadcast clips with no ball at all [F]. NHK attributes single-camera failure to occlusion by players and fixes it by sharing 3D predictions across cameras [F]. Kurowski extrapolates across gaps but notes extrapolation over more than 7 missing frames "is sometimes inaccurate" [F].
- For the invisible-net phone [DERIVED]: the frame only needs to cover a band around the horizon. A ball that exits the **top** of the frame at the net plane is above camera height, so it is a clear and the safe default. A failure to clear happens near or below the horizon, which stays in frame. Lobs that leave the frame do not hurt the net call; they do hurt touch counting and in/out.

---

## 2. Automated in/out and officiating: pro systems and phone apps

### 2.1 Professional

- **FIVB Video Challenge System Regulations 2026** [F]. Challenge types: 2.1 Ball In/Out (**only in the absence of an automated system**); 2.2 Block Touch (ball out off block; 4 hits; 2 hits by same player); 2.3 touches in defence and serve receive (New Rule Test); 2.4 Net Touch (player, between antennae); 2.5 Antenna Touch (ball or player); 2.6 Foot Fault (service line in the absence of an automated system; attack line; centre line); 2.7 Floor Touch; 2.8 Last Touch; 2.9 Reaching Beyond the Net. Max two challenges per set (lost only if unsuccessful). Challenges within 7 s of the rally end. New in 2026: teams can bookmark mid-rally actions on a tablet. **No challenge type covers "ball failed to clear the net"**, because a physical net makes that self-evident.
- **Paris 2024** [F]: "Bolt6 has been confirmed as the official automated ball tracking provider", working with Hawk-Eye, "the sole Platinum homologated video challenge provider for the FIVB". Before automation, in/out challenges were "approximately 40 percent of challenge requests and 25 percent of the processing time". No camera count given.
- **VNL 2024** [F]: innovations included "automated detection of the ball both in and beyond the antenna's space". FIVB report: "the automated in-out VCS brought the challenge review time to only about 2 minutes per match". In 2025 challenge time rose to 278 s per match (men) [F].
- **VNL 2026** [F]: remote VCS hub with Bolt6; challenge referees and the Bolt6 operator no longer travel. Pilot.
- **Bolt6 at Pro Volleyball Federation / MLVB (US)** [F][SELF]: 12 replay cameras plus 10 more 4K tracking cameras in the stands. Live in/out calls are sent to the first referee's tablet. About 1,000 close calls in season one with "average latency of under 400 milliseconds". Nearly 300 challenges averaged under 30 s. **Nothing on net calls.**
- **VideoCheck (Data Project, Lega Pallavolo Serie A)** [F][SELF]: slow-motion **human** review with up to 180 fps cameras. 19-camera layout: line cameras 8+2, block cameras 3+3, **net cameras 2**, scene camera 1, plus 3 servers. A 12-camera layout also exists. Reviews in/out, attack and service line, net, antenna and block touches. Claims to "detect 100% of violations" (marketing).
- **Hawk-Eye mechanics in volleyball**: camera count not found from an official source. A blog says about 10 cameras [S], unverified.

### 2.2 Phone apps and prototypes (only what the earlier files lacked)

| Product | Volleyball function found | Net calls? | Tag |
|---|---|---|---|
| eyes3 (Infinity Cube) | App Store lists volleyball among 5 sports; only call type described is "IN/OUT line calls"; "no extra cameras or equipment"; 4 ratings | **No** net / virtual net described | [F][SELF] |
| Balltime / Hudl Assist | "Automatically tags each touch and player". Stats 1-2 h after upload [S]. No officiating | No | [F][SELF] |
| volley-ref-ai (Hugging Face) | Automatic in/out prototype (see 1.1) | No | [F] |
| BeachLab | Phone on a tripod behind the baseline; stats and highlights, not line calls | No | [S] |
| VolleyRef, Volleyball Referee (Android, open source GuillaumeVT) | Scorekeeping / rotation apps with FIVB, USAV, beach rule sets | No (manual) | [S] |
| FairPlay (Devpost) | Covered in earlier file: in/out for volleyball, <500 ms claimed | No net call found | earlier file |
| Tennis "Net Check" (B4X forum) | Measures tennis net height from the camera preview; **user enters camera height** | Measures the net; does not judge balls | [F] |
| Baseline Vision | Advertises **net clearance** measurement, tennis only, needs its own smart camera | Measures clearance, not a virtual net | [S] |
| SpinSight | Support article on "net ball" measurement depending on tripod position and a vertical net line | Tennis net-ball | [S] |

**No app was found that makes volleyball net calls of any kind, real or virtual.**

---

## 3. Novelty check: "virtual / invisible net"

| Prior art | Sport | Mechanism | Relation to DSS | Tag |
|---|---|---|---|---|
| **US7771295B2 "Off court tennis"** (Braun & Wynne, filed 2008-10-03; **lapsed 2018-09-17** for unpaid fees) | Tennis (driveways, lawns) | Two poles; lasers swept by rotating mirrors across the net plane to retro-reflectors; a photodetector sounds or lights up when the ball interrupts the virtual net. Claim 1: "An apparatus to provide a virtual tennis net that can be placed on any convenient surface…" | **Same concept** (virtual net plus alarm), different hardware. Lapsed, so free to use, but it removes "first virtual net" as a claim | [F] |
| US4894528A "Laser beam lawn tennis net referee" (filed 1988, expired) | Tennis | Laser beams along the net top; announces net faults when the served ball touches the net | Real-net touch sensing by beam break | [F] |
| Goodminton (Devpost) | Badminton | "Creates a virtual court and net so you can play… anywhere", keeps score; mobile AR planned | Closest software claim; page returned 403, so implementation unknown | [S] |
| US 11,842,572 (tennis CV tracking) | Tennis | 3D trajectory via CV plus dynamic models, outputs "clearance over the net" | Measures clearance over a real net | [S] |
| US 9,370,704 | Tennis | Single-camera tracking; mentions a "virtual target area… in the plane in the net above the net" | Virtual target in the net plane | [S] |
| US 12599832 "Automatic umpiring system" | General | Decides whether the ball passes through a virtual plane (strike-zone style) | Generic virtual-plane judging | [S] |
| US7341530B2 "Virtual strike zone" | Baseball | Virtual plane from cameras | Analogous concept | [S] |
| US7567752 | General phones | Phone tilt sensor measures camera tilt relative to the horizon | IMU-horizon alignment, no sport | [S] |
| AR/VR badminton (Meta Quest titles, Badminton-Footwork iOS) | Badminton | Virtual courts in VR/AR games | Not for judging real play | [S] |
| Table tennis: Stiga SensorScore sensor net; ITTF congress paper on a monitoring net (0.4 mm displacement target); forum accelerometer let detector | Table tennis | Physical net sensors | Relevant to real-net mode, not the virtual net | [S] |
| Sepak takraw, footvolley, pickleball virtual net | — | **Not found** | | |
| "virtual net" volleyball (exact phrase) | — | Only video games and product codes | | [S] |

**Verdict:**
- **Not novel**: a virtual net that alarms on failure to clear (laser prior art from 2008, tennis; lapsed). Software "virtual net" claims exist as hackathon projects (Goodminton).
- **Not novel**: the geometry (textbook single-view metrology, section 4).
- **Not found, so plausibly novel as an implementation**: (a) a **phone camera placed level at regulation net height, using the IMU gravity vector so the image horizon *is* the net top**, with no physical net, for volleyball; (b) several offline phones acting as cooperating officials with an alarm on all phones; (c) volleyball-specific crossing-space logic (antennae and their "imaginary extension", ball under the net). Patent search was keyword-only on Justia and Google Patents results pages; no full-text or classification search was done (A63B 61/00, A63B 71/06, G06T 7/20). Before pitching "patentable" or "first", run a proper prior-art search.
- **Pitch wording**: "the first phone-only invisible net for volleyball we could find", with the laser prior art acknowledged.

---

## 4. Camera geometry for the invisible net

### 4.1 Points at camera height lie on the horizon

- Hoiem, Efros, Hebert, "Putting Objects in Perspective" (CVPR 2006 / IJCV 2008) [F]: with image coordinates shifted so v̂ = 0 on the horizon, "the world height y of a point can be recovered from v̂ = (y_c − y)·f/z", where y_c is camera height, z depth and f focal length. So **y = y_c gives v̂ = 0 for every depth z**: any point at camera height projects onto the horizon, and points above it project above the horizon. This assumes zero skew, unit aspect ratio, and (in their paper) negligible roll.
- [DERIVED] Consequences for DSS:
  1. **The height test needs no depth.** Above the horizon means above net height, wherever along the net the ball is.
  2. A camera whose centre lies in the net plane sees the **whole net plane as one image line**, because a plane through the camera centre projects to a line (standard projective geometry, not separately sourced). "Crossing the net plane" is therefore the ball crossing that line, and "clearing" means the ball is above the horizon at that moment. Both tests are depth-free.
  3. **What cannot be measured from one in-plane phone: position along the net.** That covers the antennae and the crossing-space side limits. Two phones at opposite ends of the same net line give elevation angles α₁, α₂ with x = L·tanα₂/(tanα₁+tanα₂). This becomes **degenerate exactly when the ball is at net height** (both angles zero). Antenna calls need a third view (for example behind the end line) or depth from apparent ball size (about 21 cm).
  4. A phone at the sideline sits roughly where the antenna is, so balls that cross outside the antenna pass beside or behind it. Mount the phones 1-2 m outside the sidelines.
  5. **Self-calibration**: the opposite phone's lens is also at net height, so it should appear exactly on the horizon. Over about 11 m that gives a visual check on pitch far finer than the IMU (assumption: about 0.03-0.04°/px for a 1080p frame with a 60-70° horizontal FOV; FOV not sourced).

### 4.2 IMU horizon accuracy and the height error it causes

| Source | Figure | Tag |
|---|---|---|
| Elias & Maas, ISPRS Annals 2020 (3 phones vs a precision IMU) | Static mode median RMSE: **pitch 0.9°, roll 0.6°** (azimuth 24°). Dynamic: pitch 2.1°, roll 2.8°. Conclusion: pitch and roll "with accuracies of a few degrees"; magnetism affects pitch and roll by <1° | [F] |
| Bosch BMI270 (common phone IMU) | Zero-g offset ±20 mg (soldered, over lifetime), so about 1.15° tilt if all on one axis; tempco ±0.25 mg/K | [S] + [DERIVED] |
| Consumer level apps review | One app off by about 4° even after calibration | [S] |
| Clinical inclinometer apps | Ankle-tilt apps within about 1° of a digital inclinometer; IMU systems 2-3° vs instrumented systems | [S] |
| Android | `GAME_ROTATION_VECTOR` / gravity sensor give tilt without magnetometer; the legacy orientation sensor is deprecated. `LENS_POSE_ROTATION` gives camera orientation "relative to the sensor coordinate system"; `LENS_POSE_REFERENCE` can be UNDEFINED when the device "cannot represent the values… accurately enough". `LENS_INTRINSIC_CALIBRATION` and `LENS_DISTORTION` exist; whether they are null on cheap phones was not checked | [F] partial |
| CTS rotation-vector crosscheck pass thresholds | Not stated on the page | not found |

Height error Δh = d·tan(θ) [DERIVED]:

| Pitch error θ | d = 3 m | 5 m | 7.5 m | 10 m |
|---|---|---|---|---|
| 0.1° (after visual self-calibration) | 0.5 cm | 0.9 | 1.3 | 1.7 |
| 0.6° (static roll median) | 3.1 | 5.2 | 7.9 | 10.5 |
| 0.9° (static pitch median) | 4.7 | 7.9 | 11.8 | 15.7 |
| 1.15° (BMI270 worst-case offset) | 6.0 | 10.0 | 15.1 | 20.1 |
| 2.0° (dynamic / poor) | 10.5 | 17.5 | 26.2 | 34.9 |

Reading: with raw IMU levelling, error is comparable to a ball radius (10.5 cm) at 5-10 m. If each end-phone judges only its **near half** of the 9 m net (≤ about 5.5 m with an offset), and pitch is refined by sighting the opposite phone, the error drops to about 1 cm. Other error terms: **mounting height** errors pass through 1:1 (a 2 cm stand error is a 2 cm net error). FIVB itself allows the real net to be up to 2 cm too high [F]. Roll error tilts the horizon line, so height error grows with distance from the image centre.

### 4.3 Lens distortion, OIS, rolling shutter

- Brown-Conrady radial model: x_u = x_d + (x_d − x_c)(K₁r² + K₂r⁴…) [F]. Radial terms move points along lines through the distortion centre, and "lines that do not go through the center of the image are bowed" [F]. [DERIVED] With the camera level and the horizon through the principal point, the horizon is a radial line and **stays straight under pure radial distortion**. Tangential (decentering) terms, principal-point offset from the image centre, and any pitch (which moves the horizon off-centre) all break this. Undistort with `LENS_DISTORTION` / `LENS_INTRINSIC_CALIBRATION` where available, or calibrate with a checkerboard.
- Ultra-wide lenses have heavy barrel distortion [F, general]. Prefer the main camera.
- **OIS / EIS** shift or warp the image independently of the IMU reading, so disable them (`LENS_OPTICAL_STABILIZATION_MODE`, video stabilization off). This is engineering inference; no source measured it.
- Rolling shutter skew on a fast ball: not researched (gap).

---

## 5. Net-touch detection (real-net mode)

### 5.1 Rules (FIVB Official Volleyball Rules 2025-2028) [F]

- 2.1: net top 2.43 m men / 2.24 m women, measured at court centre; over the sidelines it must not exceed the official height by more than 2 cm.
- 2.4: antennae 1.80 m long, top 80 cm above the net, "part of the net and laterally delimit the crossing space".
- 10.1.1: ball must cross "within the crossing space", bounded below by the top of the net and at the sides by "the antennae, and their imaginary extension".
- **10.2: "While crossing the net, the ball may touch it."** It applies in rally and on serve. The serve fault (12.6.2.1) is only failing to cross completely through the crossing space, or touching a teammate.
- 10.3.1: a ball driven into the net may be recovered within the three hits.
- 11.3.1: "Contact with the net by a player between the antennae, during the action of playing the ball, is a fault". That action includes take-off, hit (or attempt) and landing.
- 11.3.2: touching posts, ropes or the net **outside** the antennae is allowed unless it interferes.
- 11.3.3: if the ball driven into the net makes the net touch an opponent, no fault.
- 8.4.3: ball out if it touches antennae, ropes, posts or net outside the side bands. 8.4.4: out if it crosses the net plane outside the crossing space. 8.4.5: out if it crosses completely under the net.

So an accelerometer on the net sees ball contacts, which are legal, and player contacts, which are faults only when between the antennae and during the action of play. **Ball vs player and inside vs outside the antennae** must come from the camera.

### 5.2 Prior systems and research

| Item | Mechanism | Ball vs player? | Tag |
|---|---|---|---|
| US4398724A (1983) volleyball net-touch detector | Wire-mesh antennas in the net pick up 60 Hz lighting hum through a player's body; shows which side; "net touch by the volleyball does not actuate the system since it is of dielectric material" | **Yes, by physics** (capacitive). Indoor mains hum assumed, so it would likely fail outdoors in a village | [S] |
| Earlier Pelfrey patent (4,081,798) | Detects ball striking the net top | No, cannot distinguish player from ball | [S] |
| Union College senior project (2019, A. Thaxter) | Accelerometer on the net; LED tells referees whether a person touched and which side | Method and results **not reported** | [F] |
| Tennis let-detection patents (US11878230 etc.) | Net-cord accelerometer calibrated to gravity, alerts the umpire device above a threshold | Serve-only context | [S] |
| Tennis net-tension let patents (US10272307 family) | Force sensor on the centre strap | — | [S] |
| Table tennis | ITTF congress paper: detector sensitivity target 0.4 mm net displacement; Stiga SensorScore sensor net | — | [S] |
| VideoCheck pro | 2 dedicated net cameras, human review | Human | [F] |
| Automated pro net-touch detection | **Not found**. FIVB still treats net touch as a challenge for video review | — | [F] |

### 5.3 Block-touch detection research

- Kurowski et al. 2018 [F]: 2D trajectory-deviation test (5 of 6 positions off a fitted polynomial) at **180 fps**. Tracking accuracy and speed are reported, but **no precision/recall for block touches** was given in the parts read. At 30-60 fps a fingertip block may change the trajectory by less than one frame-to-frame step (0.4-1.25 m per frame at pro speeds) [DERIVED].
- Hsu et al. (NCTU thesis 2011 / IEEE ICME 2012): spiking and blocking event detection with blocking-location detection [S]. Accuracy not seen.
- VNL-STES spots "Block" events temporally (mTAP 68.44 across classes) [F]. That is event spotting, not touch-vs-no-touch.

---

## 6. Action recognition: touch counting, double contact, catch

- **Rules** [F]: max three team hits plus the block (9.1, 14.4.1: a block contact is not a team hit). Double contact (9.3.4) is a fault except at the block (9.2.3.1) and at the team's first hit, where consecutive contacts are allowed "during one action" (9.2.3.2). Catch (9.3.3): ball "caught and/or thrown; it does not rebound".
- **Automatic Double Contact Fault Detection in Outdoor Volleyball Videos**: Kumari, Kumar, Hu, Saini, CVIP 2021 (Springer CCIS, 2022) [F] (metadata only). The authors' affiliations suggest an Indian institute plus Taiwan (not confirmed). It is the **only double-contact paper found** and is about outdoor volleyball. Method, dataset and accuracy **not found** (abstract not retrieved). Worth getting: it may hold Indian outdoor footage.
- Touch/event detection: VNL-STES (serve, receive, set, spike, block, score) [F]; VolleyVision action detector (5 classes, mAP50 92.31%) [F]; Balltime / Hudl touch tagging offline [F][SELF]; Ibrahim dataset (9 person actions) [S].
- **Not found**: any paper reporting accuracy for live **touch counting / four-hits** detection, or for **catch / lift** detection from video. Four-hits counting reduces to ball-trajectory direction changes plus nearest-player attribution. That is feasible offline but unproven; at 30 fps, quick consecutive touches will be missed.

---

## 7. Rules for no-net play and local variants

- The FIVB rules assume a physical net. A no-net game must define, at least: the crossing space (top = virtual net height; sides = antenna positions and their "imaginary extension", which the rules already use [F]); whether a ball whose **centre** passes at net height but whose **bottom** is below counts (a real net would deflect it; Rule 10.2 lets a ball touching the net continue); ball under the net (8.4.5, 10.1.3); and "net touch" (meaningless with no net, but a centre-line rule 11.4.3 still applies).
- **Shooting ball (India)** [F, Jharkhand State Shooting Ball Association rules page]: court 32½ × 65 ft. Net 1 m wide; **height 8'2" at the ends / 8'1" at centre (about 2.49 / 2.46 m [DERIVED]); women 7'6" (about 2.29 m)**. Poles 8'2". Team "Seven + three". Fingers and open hands not allowed. Single-hand smash on the first ball allowed. Underhand returns have crossing constraints. Headers must cross the net. **Contact with net or poles during play is a foul.** Officials: referee, second referee, 2 line-men, scorer. Scoring not stated.
- Shooting Ball Federation of India appears on the government list of recognised federations (term 2024-2028) [S]. First national championship 1976, Delhi [S]. Haryana women's team (7 of 12 from Jhajjar district) won silver at the nationals in Abohar, Punjab [S]. Ball is soft leather with a bladder; underhand serve vs volleyball's smash serve [S].
- "Shooting volleyball" (Pakistani page, also describing North India) [F]: 7 players (3 back, 3 centre, 1 net-man); net height "7.2 to 7.5 ft" now (earlier 8 ft), **6 ft in Pakistan**, "7 to 8 ft" in North India. Two-handed punching. A ball into the net is out. Where played: Pakistan, North India, and claims of the USA, East Africa, Italy, Canada (unverified).
- **Implication**: net height must be a **user setting**, not just 2.43 / 2.24 m. Shooting ball treats net contact as a foul, unlike FIVB.
- Rope-net or no-net village volleyball rule sets: **not found** in writing. VFI states FIVB rules apply "unless otherwise modified" [S]. Organisers add their own.

---

## 8. Volleyball in India

| Fact | Figure | Tag |
|---|---|---|
| Prime Volleyball League S4 (Oct 2025, Hyderabad, 10 teams, 38 games, Sony TV plus YouTube) | 239 M views (live TV plus YouTube); 88.2 M cumulative live TV (+7%); "1.1 billion" content views; 105 M social engagements; TV audience 57% male / 43% female | [S][SELF] |
| PVL S1 / S2 | S1: 41 M TV viewers (Sony); S2: 206 M cumulative TV vs "133 M" for S1 (conflicting S1 figures) | [S] |
| Isha Gramotsavam 2025 (17th, rural; men's volleyball, women's throwball, plus others) | about 5,472 teams, 35,000+ villages, about 63,220 participants (12,000+ women), 183 locations; another report says 50,000+. Men's volleyball winner prize ₹5,00,000. 2026 projection: 80,000 players, 40,000 villages, ₹1 crore pool | [S] |
| Regional strength | Kerala, Tamil Nadu, Karnataka main hubs; pockets in Punjab and Odisha; many inter-village tournaments in Madurai district; TN won both Khelo India Beach Games 2025 titles | [S] |
| Grassroots cost | Assam's Brahmaputra Volleyball League: ball + net + two bamboo poles about ₹2,500; villagers knitting nets | [S] |
| Village prizes | MP village tournament awarded goats (2013) | [S] |
| National ranking | India 27th in the world (2013); senior men "54th" (undated) | [F] Wikipedia |
| Sponsorship | "a major problem for the sport is the lack of sponsors" | [F] Wikipedia |
| National participation numbers | **not found** | |
| Apps used locally | SportVot (grassroots streaming with score graphics, includes volleyball) [S]; TNVL app (Tamil Nadu Volleyball League, Sporfy) [S]; FanCode streaming [S]. No app found that does officiating for Indian local volleyball | [S] |

---

## 9. Real-time alarm feasibility

Latency budget for "ball failed to clear, sound an alarm on every phone" [DERIVED, inputs tagged]:

| Stage | Estimate | Basis |
|---|---|---|
| Wait for crossing plus confirmation frames (2-3 frames after crossing) | 33-100 ms at 30 fps; 17-50 ms at 60 fps | arithmetic |
| Capture / ISP pipeline | not measured in sources | gap |
| Detector inference per frame | about 1-2 ms flagship NPU; 75-355 ms mid-range | earlier file 03 [S35, S36] |
| Phone-to-phone message (Wi-Fi hotspot / Direct / BLE) | **not found** in this pass | gap |
| Audio output | 2021 average round-trip of top 20 Android phones: 39 ms; without low-latency mode 205 ms round-trip (Oboe test) | Android Developers blog / Oboe guide [S] |
| Sound travel over 10-20 m | 29-58 ms | 343 m/s |
| Human auditory reaction | about 100-200 ms (sprint-start research: rarely under 100 ms; clinical RT about 200 ms visual-drop) | [S] |
| **Pro benchmark** | Bolt6 live in/out "under 400 milliseconds" | [F][SELF] |

Reading: on a flagship with AAudio low-latency mode, an alarm about **150-300 ms** after the crossing looks reachable. On mid-range phones, inference dominates, unless detection runs on a cropped band around the horizon at low resolution (inference, not measured). A ball at 15-25 m/s travels 2-7 m in 150-300 ms, so the alarm usually sounds before the receiving team's first touch. Because the call can also be applied after the rally (as with FIVB's 7-second challenge window), 1 s latency would still be usable [DERIVED]. Live 30-60 fps analysis is possible because no high-speed session is needed. The earlier file showed live frame access is the blocker only at 120/240 fps.

---

## 10. Call → pro tech → phone feasibility → evidence

| Call | Pro tech today | Phone feasibility | Evidence |
|---|---|---|---|
| Ball clears net height (no-net mode) | None (physical net); laser virtual net prior art (tennis, lapsed) | **Green/Amber** | Hoiem horizon geometry [F]; IMU 0.6-0.9° static [F] gives 5-8 cm at 5 m; self-calibration via the opposite phone [DERIVED]; must interpolate the crossing at 30-60 fps [DERIVED]. Untested in the field |
| Ball crosses outside antenna / crossing-space sides | VNL automated "in and beyond the antenna's space" [F]; VideoCheck cameras [F] | **Amber/Red** | Two in-plane phones degenerate at net height [DERIVED]; needs a third view or ball-size depth |
| Ball under the net (lower space) | Referee | **Amber** | Same in-plane camera: below horizon at the net-plane line; occlusion by players likely |
| Ball in/out on side/end lines | Bolt6 automated (22 cameras at PVF, <400 ms) [F]; Hawk-Eye; VideoCheck | **Amber** (good lines), **Red** (lime faded or no lines) | eyes3 claims [F][SELF]; volley-ref-ai prototype needs visible lines [F]; earlier-file SwingVision analogue; no-line courts need tap-placed virtual lines |
| Net touch by player (real net) | Human video review with net cameras [F]; no automation found | **Amber** (detect a touch), **Red** (reliable ball-vs-player and inside-antenna attribution) | Ball-net contact legal (10.2) [F]; capacitive 1983 patent [S]; accelerometer student project with no results [F] |
| Serve touches net | Not a fault (FIVB) | **Green** (no call needed) | Rule 10.2 / 12.6.2 [F] |
| Antenna touch (ball or player) | VCS challenge, video [F] | **Amber** | Accelerometer on the antenna plausible [DERIVED]; not tested |
| Block touch | VCS challenge, block cameras (6 in VideoCheck) [F] | **Red** at 30-60 fps; Amber at 180 fps offline | Kurowski 180 fps trajectory deviation [F] |
| Four hits / touch count | Referee plus VCS block-touch challenge | **Amber** offline, **Red** live | Balltime touch tags offline (1-2 h) [S]; VNL-STES mTAP 68.44 [F]; no counting accuracy published |
| Double contact / catch | Referee only (not challengeable except block cases) | **Red** | One 2022 paper, results not seen [F] |
| Centre-line / foot faults | VCS challenge; service line automated where available [F] | **Amber/Red** | Out of scope for now |
| Score, rotation, sideout | Scoresheet / e-scoresheet | **Green** | Many existing apps (VolleyRef, open-source Android referee app) [S] |
| Alarm on all phones | Bolt6 tablet push <400 ms [F] | **Green/Amber** | Audio 39 ms round-trip average [S]; phone-to-phone latency not measured |

---

## 11. Open gaps

1. Full-text and classification patent search for camera/IMU virtual nets (A63B 61/00, A63B 71/06, A63B 2220/806, G06T 7/70). The final novelty query was not run because the search budget was exhausted.
2. The Goodminton Devpost page (403): how its virtual net works.
3. The Kumari et al. 2022 double-contact paper: method, dataset (Indian outdoor?) and accuracy.
4. Measured camera-vs-IMU misalignment on budget Android phones, and whether `LENS_POSE_ROTATION` / `LENS_DISTORTION` are null on them.
5. Field test: horizon accuracy at 2.43 m outdoors (wind on a tripod, sun heating the IMU, tempco ±0.25 mg/K [S]).
6. Village-level ball speeds, rally lengths and lighting (dusk play, floodlights).
7. Phone-to-phone message latency offline (Wi-Fi Direct, hotspot, BLE, Nearby Connections).
8. Rolling-shutter effect on ball height at the crossing.
9. National volleyball participation in India, and the number of village tournaments a year.
10. Written rules for rope-net / no-net street volleyball in India.
11. Hawk-Eye volleyball camera count (only a blog figure).
12. Any vendor (Bolt6, Hawk-Eye, Data Project) automating net-touch detection; none found.

---

## 12. Sources

Rules and pro systems
- FIVB Official Volleyball Rules 2025-2028: https://www.fivb.com/wp-content/uploads/2025/01/FIVB-Volleyball_Rules2025_2028-EN-v05.pdf [F]
- FIVB Volleyball VCS Regulations 2026: https://www.fivb.com/wp-content/uploads/2024/05/VCS-Regs-2026_clean-v2.pdf [F]
- 2025 Beach VCS regs: https://www.fivb.com/wp-content/uploads/2024/07/2025-Beach-Volleyball-Video-Challenge-System-Regulations_Mar-2025.pdf [S]
- FIVB/Paris 2024 officiating technology: https://www.fivb.com/the-fivb-and-paris-2024-announce-best-in-class-officiating-technology-partnership-for-the-olympic-games-paris-2024/ [F]
- VNL 2024 innovations: https://www.fivb.com/innovations-unveiled-for-the-2024-edition-of-the-volleyball-nations-league/ [F]
- VNL 2026 remote VCS hub: https://www.fivb.com/volleyball-nations-league-2026-to-introduce-remote-video-challenge-system-hub/ [F]
- VNL 2024 Technical and Data Report: https://www.fivb.com/wp-content/uploads/2025/04/FIVB-Technical-and-Data-Report-07.05.2025.pdf [F]
- VNL 2025 Technical and Data Report: https://www.fivb.com/wp-content/uploads/2025/04/VNL2025_Technical_Data-Report.pdf [F]
- Bolt6 / PVF (MLVB): https://mlvb.com/news/2024/05/pro-volleyball-federation-announces-exclusive-extension-with-bolt6-technology [F]
- VideoCheck brochure (Data Project): https://dataprojectweb.blob.core.windows.net/productbrochure/VO/English/VideoCheck_About.pdf [F]
- Hawk-Eye volleyball cameras blog: https://regensports.substack.com/p/hawk-eyes-watchful-gaze-revolutionising [S]

Ball tracking, datasets, action
- VolleyVision: https://github.com/shukkkur/VolleyVision [F]
- WASB (arXiv 2311.05237): https://arxiv.org/html/2311.05237v2 [F]; code https://github.com/nttcom/WASB-SBDT
- NHK multi-view volleyball tracking (ICPR 2016): https://vision.unipv.it/CV/materiale2016-17/2nd%20Choice/0197.pdf ; https://ieeexplore.ieee.org/document/7900050 [F]
- Kurowski et al. 2018, ball tracking for block touches: https://czasopisma.pan.pl//Content/115329/PDF/main.pdf ; https://wydawnictwo.pan.pl/index.php/opelre/article/view/704 [F]
- Chen et al. 2011 single-camera volleyball 3D: https://ir.lib.nycu.edu.tw/bitstream/11536/16404/1/000305805300009.pdf [S]
- Miyata & Saito CVPRW 2017: https://openaccess.thecvf.com/content_cvpr_2017_workshops/w2/papers/Miyata_Ball_3D_Trajectory_CVPR_2017_paper.pdf [S]
- arXiv 2506.05763: https://arxiv.org/pdf/2506.05763 [S]
- VNL-STES: https://hoangqnguyen.github.io/stes [F]
- Sports action recognition survey (Ibrahim dataset stats): https://arxiv.org/pdf/2206.01038 [S]
- Double-contact paper metadata: https://api.crossref.org/works/10.1007%2F978-3-031-11349-9_11 [F]
- Hsu et al. spiking/blocking thesis: https://ir.lib.nycu.edu.tw/bitstream/11536/48306/1/557101.pdf [S]
- volley-ref-ai: https://huggingface.co/Davidsv/volley-ref-ai [F]
- Roboflow volleyball sets: https://universe.roboflow.com/aivolleyballref/volleyball_detection ; https://universe.roboflow.com/daniel-eqnnu/volleyball_ball_object_detection_dataset-3jez2 ; https://universe.roboflow.com/carmens-workspace/fsl-vball-action-recognition [S]
- Ball speed studies: https://pubmed.ncbi.nlm.nih.gov/33798256/ ; https://orbi.uliege.be/bitstream/2268/107039/2/Cloes%20et%20al%2c%2004%2c%20Thessaloniki%2c%20poster.pdf ; https://jhp-ojs-tamucc.tdl.org/JHP/article/view/jshp.0053.2015 ; https://journals.muni.cz/studiasportiva/article/view/7351 ; https://ped.muni.cz/en/research/research-and-development/publications/2394657 [S]

Apps
- eyes3: https://apps.apple.com/us/app/eyes3/id1478586247 [F]
- Hudl Balltime: https://www.hudl.com/products/balltime [F]; https://www.hudl.com/blog/ai-volleyball-stats [S]
- BeachLab: https://apps.apple.com/us/app/beachlab-beach-volleyball-ai/id6757441982 [S]
- VolleyRef: https://apps.apple.com/us/app/volleyref-volleyball-referee/id6759406148 [S]; open-source referee app https://github.com/GuillaumeVT/volleyball-referee-android-app [S]
- Tennis Net Check: https://www.b4x.com/android/forum/threads/net-check-tennis.52546/ [F]
- Baseline Vision: https://apps.apple.com/app/id1511793266 [S]
- SpinSight net ball: https://intercom.help/spinsight/en/articles/12638736-why-does-the-app-sometimes-measure-a-net-ball [S]
- SportVot: https://apps.apple.com/ne/app/sportvot/id6499264243 [S]; TNVL: https://apps.apple.com/lt/app/tnvl/id6475762226 [S]

Novelty / patents
- US7771295B2 Off court tennis (virtual net): https://patents.google.com/patent/US7771295 [F]; application https://patents.justia.com/patent/20100087278 [S]
- US4894528A laser lawn tennis net referee: https://patents.google.com/patent/US4894528 [F]
- US 11,842,572: https://patents.justia.com/patent/11842572 [S] (fetch 403)
- US 9,370,704: https://patents.justia.com/patent/9370704 [S]
- Automatic umpiring system US12599832: https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/12599832 [S]
- Virtual strike zone US7341530B2: https://patents.google.com/patent/US7341530B2/en [S]
- Image alignment tilt sensor US7567752: https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/7567752 [S]
- Goodminton: https://devpost.com/software/goodminton [S] (fetch 403)
- Volleyball net-touch patent US4398724A: https://patents.google.com/patent/US4398724 [S]
- Tennis net-fault device US5585778: https://patents.google.com/patent/US5585778 [S]
- Let detection (accelerometer) US11878230B2: https://patents.google.com/patent/US11878230 [S]
- Net tension let indication: https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/10272307 [S]
- Union College net monitoring project: https://steinmetz.union.edu/node/4131 [F]
- Table tennis net sensor: https://sasportssience.blob.core.windows.net/ijtts/IJTTS_8_pdf%20files/MK12_Ng%20K%20K_56-61.pdf ; https://www.rfidjournal.com/?p=72475 ; https://www.tabletennisdaily.com/forum/goto/post?id=526813 [S]
- Meta Quest badminton (AR/VR): https://www.meta.com/experiences/badminton-battle/6942168869161691/ [S]

Geometry and sensors
- Hoiem, Efros, Hebert: https://www.cs.princeton.edu/courses/archive/fall07/cos597B/papers/hoiem-objects-perspective.pdf [F]; IJCV https://www.ri.cmu.edu/pub_files/2008/10/ijcv2008ObjectsInPerspective.pdf
- Elias & Maas 2020 (ISPRS Annals V-1-2020-181): https://isprs-annals.copernicus.org/articles/V-1-2020/181/2020/isprs-annals-V-1-2020-181-2020.pdf [F]
- BMI270 datasheet/flyer: https://cdn.sparkfun.com/assets/5/c/0/0/d/bst-bmi270-ds000.pdf ; https://mouser.com/pdfdocs/Product_flyer_BMI270.pdf [S]
- Level apps review: https://www.protoolreviews.com/news/level-app-can-pros-trust-smartphone/35102 [S]; clinical apps https://pmc.ncbi.nlm.nih.gov/articles/PMC8900712 [S]
- Android position sensors: https://developer.android.com/develop/sensors-and-location/sensors/sensors_position [S]
- Android CameraCharacteristics: https://developer.android.com/reference/android/hardware/camera2/CameraCharacteristics [F partial]
- Android rotation vector CTS: https://source.android.com/docs/compatibility/cts/rotation-vector [F] (no thresholds)
- Distortion (optics): https://en.wikipedia.org/wiki/Distortion_(optics) [F]

Latency
- Android audio latency update (2021): https://android-developers.googleblog.com/2021/03/an-update-on-androids-audio-latency.html [S]
- Oboe low-latency audio: https://developer.android.com/games/sdk/oboe/low-latency-audio [S]
- Reaction time (sprint starts, Pain & Hibbs 2007): https://dspace.lboro.ac.uk/2134/6600 [S]; collegiate athletes RT: https://pubmed.ncbi.nlm.nih.gov/32320283/ [S]
- Hawk-Eye: https://wikipedia.com/wiki/Hawk_Eye [S]

India and variants
- Shooting ball rules (Jharkhand assoc.): https://jharkhandstateshootingballassociation.blogspot.com/p/rules-regulation.html [F]
- Shooting volleyball (Pakistan page): https://maswrestlingpak.com/?p=1933 [F]
- ThePrint Haryana shooting ball: https://theprint.in/feature/how-it-took-a-haryana-village-to-fund-journey-of-womens-shooting-ball-team-to-nationals/928641 [S] (fetch blocked)
- Recognised federations list (Rajya Sabha PQ): https://rsdebate.nic.in/bitstream/123456789/759272/1/PQ_267_20032025_S211_p1_p6.pdf [S]
- PVL S4 viewership: https://www.tribuneindia.com/news/business/prime-volleyball-league-sets-new-viewership-benchmark-for-emerging-sports-leagues-s4-records-239-million-views/ [S]; https://indiantelevision.com/news-headline/set-point-pvl-season-4-spikes-big-with-a-digital-first-play-260113/ [S]
- PVL S1/S2: https://indiantelevision.com/news-headline/sony-records-41-million-tv-viewers-for-pvl-maiden-season-220319/ ; https://khelnow.com/volleyball/2023-03-prime-volleyball-league-season-2-increase-tv-vierwership [S]
- Volleyball in India: https://en.wikipedia.org/wiki/Volleyball_in_India [F]
- Regional popularity: https://www.sportskeeda.com/volleyball/indian-volleyball-making-right-noises-despite-all-odds ; https://thebridge.in/featured/national-sports-day-thriving-volleyball-culture-in-kerala/ ; https://ianslive.in/kibg-2025-how-tamil-nadus-fisherman-community-is-fuelling-indias-beach-volleyball-growth--20250526163030 [S]
- Isha Gramotsavam 2025: https://isha.sadhguru.org/magazine/forest-flower/2025/10/isha-gramotsavam-2025---igniting-the-rural-spirit.html ; https://navjeevanexpress.com/rural-india-gears-up-for-isha-gramotsavam-2025-grand-finale-in-coimbatore ; https://telanganatoday.com/isha-gramotsavam-to-unite-80000-rural-athletes-across-india ; https://consciousplanet.org/en/gramotsavam/volleyball [S]
- Brahmaputra Volleyball League: https://idronline.org/article/youth/how-a-volleyball-league-rallies-thousands-of-youths-in-assam/ [S]
- Goat prizes: https://www.upi.com/Odd_News/2013/11/13/Top-teams-in-Indian-volleyball-tournament-get-their-goats/72251384380332/ [S]
- VFI policy: https://telanganatoday.com/volleyball-federation-of-india-announces-new-policy-for-professional-leagues [S]
