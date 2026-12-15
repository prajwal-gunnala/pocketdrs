# 00 · Research index and validation notes

Research was split across four parallel research agents (smaller model). Each wrote one report. The lead reviewer then **independently re-checked the claims that drive the pitch** with separate web searches before anything entered the deck or product docs.

## Reports

| File | Topic |
|---|---|
| [01-cricket-competitors.md](01-cricket-competitors.md) | Amateur/grassroots cricket DRS, ball-tracking and scoring apps (16 products) |
| [02-basketball-and-multisport-competitors.md](02-basketball-and-multisport-competitors.md) | Basketball AI tracking, automated refereeing, phone line-calling apps, papers |
| [03-technical-feasibility.md](03-technical-feasibility.md) | Papers, datasets, on-device performance, CameraX high-speed, multi-phone sync, risks, per-feature verdicts |
| [04-market-data.md](04-market-data.md) | Market sizes, grassroots cricket numbers, DRS cost, smartphone reach, TAM/SAM/SOM (assumption-based) |

## Claims independently verified by the reviewer

| Claim | Verdict | Where used |
|---|---|---|
| Fulltrack AI exists; Harvard-founded; single-phone ball tracking; LBW-only DRS trial in Darwin (2026); server processing, ~90 s per review | ✅ Verified (multiple outlets; ~85% agreement figure is single-source) | Deck slide 8, product §6 |
| Khel.ai sells league DRS with installed cameras and cloud processing; claims no-ball/run-out automation | ✅ Verified as **company claims** (press releases) | Deck slide 8 |
| CricHeroes 2025: 4,872,624 matches; 12,380,543 active players; 3.34M tennis-ball vs 1.33M leather-ball matches | ✅ Verified on CricHeroes blog (company-reported) | Deck slides 2–3 |
| Google Research libsoftwaresync: < 250 µs multi-phone sync (ICCP 2019, Apache-2.0, not maintained since 2021) | ✅ Verified | Deck slide 7, architecture |
| SwingVision 97% correct within 10 cm | ⚠️ Company-reported; ITF approval explicitly does **not** verify accuracy | Deck slide 8 (labelled company-reported) |
| CameraX 1.5 high-speed: experimental, device-dependent, preview ~30 fps | ✅ Verified (Android Developers blog) | Architecture |
| Box-cricket 6.45 lakh matches (2025) | ❌ Not confirmed by reviewer — **not used** | — |

## Decisions changed because of the research

1. **Ball tracking:** ByteTrack/Kalman alone drifts 31–114 px on small fast balls → ball uses detection + physics fit (TrackNet-style later); ByteTrack only for players.
2. **Live analysis:** high-speed sessions reportedly don't support live frame access → confirmed **record-then-analyse** design.
3. **Scope downgrades:** stumping → stretch (occlusion, no papers); travelling → stretch/beta (no product, dataset or validated paper); double dribble → roadmap. Make/miss stays MVP (most proven).
4. **Positioning:** don't lead with LBW (Fulltrack's focus; hardest call). Lead with on-device, offline no-ball + run-out with explainable replay and UNSURE.
5. **Honesty:** the phone-DRS idea isn't new; the pitch now names real competitors instead of generic categories.

## Known gaps
- No national count of turf/box-cricket venues or amateur leagues.
- No basketball participation figure for India.
- Several paywalled market reports seen only as summaries (marked in 04).
- On-device latency for Pose Landmarker / YOLO on the iQOO 16 must be measured.

---

## Round 2 (Dec 15, 2026) — DSS research

Six more research agents each wrote one report, building on files 01–04 without repeating them.

| File | Topic |
|---|---|
| [05-cricket-officiating.md](05-cricket-officiating.md) | Every cricket call: MCC Laws, pro tech (Hawk-Eye, UltraEdge, ECB DRS 2026), phone feasibility, LBW, edges, catches, boundaries, gully rules |
| [06-volleyball.md](06-volleyball.md) | Volleyball tracking, automated in/out, invisible-net geometry and novelty, net touch, India |
| [07-basketball.md](07-basketball.md) | FIBA / 3x3 rules, NBA automated officiating, phone feasibility per call, India |
| [08-multi-phone-system.md](08-multi-phone-system.md) | iQOO 16, clock sync, offline networking, shared map, live detection vs high-speed capture, latency, heat, privacy |
| [09-broadcast-experience.md](09-broadcast-experience.md) | AI commentary, on-device LLMs, Indian-language TTS, voice review, highlights, scoreboards, TV, streaming |
| [10-training-and-market.md](10-training-and-market.md) | Camera training/exergame products and evidence; competitors; Indian market and prices |

### How round 2 was checked
- Every figure in these files carries a tag: [F] read on a fetched page, [S] search snippet only, [SELF] company claim, [CALC]/[DERIVED]/[ARITH] the agent's own arithmetic, [INF] inference.
- **Unlike round 1, the claims were not independently re-searched by a reviewer.** The session's shared web-search limit (200) ran out during round 2. The figures used in `docs/` were checked against the text of these reports only.
- Search coverage was uneven: `07-basketball.md` got 5 searches and relied on page fetches; `05-`, `06-`, `08-`, `10-` ran out near the end. "Not found" in these files means "not found in a limited pass".

### Corrections to round 1 (from round 2)
1. Crick-net (cited in 03 for waist-high no-balls) was withdrawn by its author in Jan 2021 [F] — `05-`.
2. ECB DRS 2026 already lists "Auto No ball" for front-foot calls [F] — `05-`.
3. The MCC 2026 Laws are in force from October 2026; the rules engine should target them [F] — `05-`.
4. UMP's second device is an "Audio Recorder", so UMP is prior art for multi-phone audio edge detection [S] — `05-`.
5. In high-speed sessions auto-exposure is forced, so "short exposure to cut blur" at 240 fps is not possible [F] — `08-`.
6. libsoftwaresync is Pixel-only and its repo was archived in April 2026; newer methods (UDP ping, RecSync) work across devices [F] — `08-`.
7. Multi-phone officiating exists at pro level (Genius Sports Dragon, 28+ iPhones per Premier League stadium) [F] — `10-`.
8. HomeCourt and Active Arcade have not been updated since 2022 [F] — `10-`.

### Open gaps after round 2
- **Cricket:** phone or two-camera LBW accuracy; tennis/tape-ball bounce studies; grounded-catch and boundary detection papers; high-fps tennis-ball datasets; protective phone mounts.
- **Volleyball:** full patent search for virtual nets; Goodminton's method; Kumari 2022 double-contact paper; national participation figures.
- **Basketball:** 2025–26 apps calling violations; last-touch and foul-detection papers; India participation and court counts.
- **System:** iQOO 16 third-party high-speed access and video out; measured end-to-end call latency; 60–90 min heat test; Nearby Connections figures.
- **Experience:** Indian-language quality of small on-device LLMs; keyword spotting in ground noise; wired TV latency; local-stream viewership.
- **Market:** tennis-ball DRS rental prices; tournament entry fees; share of Indian phones that record 120/240 fps.
