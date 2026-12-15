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
