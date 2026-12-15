# 02 · Product — DSS (DRS for Street Sports)

> **Status:** pitch stage for the iQOO Builders Cup 2026 (Open Innovation track). **Nothing is built yet.** Everything under "Product" below is **design intent**, not a measured result. Every figure in this document is sourced from `research/`; the source file is named next to it. Tags follow the research files: [F] read on a fetched page, [S] search snippet only, [SELF] company claim.

DSS turns the phones players already carry into the officials, the equipment, the review system and the broadcast crew for a street game. Several phones are placed around the game. Each phone takes one role, the phones connect offline, and together they make instant calls, run reviews with a confidence band and "umpire's call", and add commentary, a scoreboard and highlights. The first build covers **cricket, volleyball and basketball**.

This replaces the earlier PocketDRS product definition (one phone, cricket + basketball). How and why the idea changed is in `docs/01-ideation.md` §6.

---

## 1. Problem (evidence)

- **Grassroots sport is large and mostly informal.** CricHeroes recorded 4.87M matches and 12.4M active players in 2025; tennis-ball matches outnumbered leather-ball matches about 2.5 : 1 (3.34M vs 1.33M) [F, SELF] — `04-market-data.md`.
- **Pro review technology is out of reach.** Press estimates put DRS/Hawk-Eye at about USD 10,000–15,000 (≈ ₹9–13 lakh) per match day in Indian domestic cricket [F, press estimate] — `04-market-data.md`.
- **Even professionals rely on review for these calls.** At Paris 2024, in/out was about 40% of volleyball challenges before automated tracking [F] — `06-volleyball.md`. NBA out-of-bounds reviews average about 40 s [F] — `07-basketball.md`.
- **Street games lose the official and the equipment.** Gully guides say LBW is "almost always removed" because there is no neutral umpire, and the umpire usually comes from the batting side [F] — `05-cricket-officiating.md`. Indian village volleyball is often played with rope nets and no lines; FIBA 3x3 allows court markings "adapted to the available space" [F] — `06-volleyball.md`, `07-basketball.md`.

## 2. Users

| User | Need | Willingness to pay (evidence) |
|---|---|---|
| Street / gully / village players | A neutral umpire, equipment they don't have, replays | Free tier. Not measured. |
| Turf and box-cricket venues | Differentiate the venue | Turf bookings ₹600–1,500 per hour in Pune [S], ₹800–2,500 in Gurgaon [F] — `10-training-and-market.md` |
| Local tournaments and leagues | Fair calls, streams, highlights | CricHeroes streaming about ₹199 per match (2023) [S]; highlights ₹29–49 [F, SELF] — `10-`, `09-` |
| Academies, schools, colleges | Practice and fair practice matches | Not measured |

No price for DRS rental at tennis-ball tournaments was found (`10-training-and-market.md`, open gaps).

## 3. Product (design intent)

### 3.1 Phones and roles
Android cannot run live frame analysis inside a 120/240 fps high-speed session (no ImageReader output; exposure forced to auto) [F] — `08-multi-phone-system.md`. DSS therefore gives each phone one role:

| Role | Job |
|---|---|
| **Caller** | Normal 60 fps session; on-device detection; triggers instant calls |
| **Recorder** | 240 fps segments for slow-mo review; microphone for edge sounds |
| **Hub** | Hotspot leader, clock sync, fuses views into one decision, sends calls to every phone, scoreboard, TV output |
| **Equipment** | Phone acts as the net, a line or the boundary |

One phone works alone; each added phone adds views and calls. Setup: place phones → tap stumps / net ends / rim / line corners (or lay a printed calibration mat) → the hub builds one shared map → play. A bumped phone is detected by its motion sensor and asks for a re-tap.

### 3.2 Two kinds of calls
- **Instant calls:** calls a camera can settle by geometry. A whistle plus a voice call ("Out!", "Net!", "Wide!", "Four!", "Three!") plays on every phone so play stops.
- **Review calls:** hard calls. "Review" (voice or button) replays every angle in slow-mo with the AI's track, a **confidence band**, an **umpire's-call** zone when the margin is small, and **UNSURE** when the camera can't see. Players make the final call.

The split follows the evidence: professional systems automate only objective calls (volleyball in/out, NBA goaltending with a human-picked frame) and keep the rest for human review [F] — `06-`, `07-`. Pro cricket also refuses to overturn far-from-stumps LBWs (ECB DRS 2026: not-out stands when impact is ≥ 300 cm from the stumps, or 250–300 cm with < 40 cm pitching-to-impact) [F] — `05-`.

### 3.3 Cricket

| Phone | Instant | Review |
|---|---|---|
| Main umpire (bowler's end) | Wide, bowled, front-foot no-ball | Run-out at bowler's end, line and length |
| Leg umpire (square of batter) | Waist-high no-ball (ball height at the crease vs the batter's recorded waist height — the method IPL Hawk-Eye uses [F]) | Run-out and stumping at batter's end, impact height |
| Keeper's end | — | Edge / caught behind (microphone: bat crack vs pad thud, plus deflection in the track) |
| Boundary phones | Four or six, wall/house out, boundary out | Boundary catch, clean vs bounced catch |
| All pitch phones | — | **LBW review**: pitched in line, impact in line, bat or pad first, predicted path to the stumps, confidence band, umpire's call |

Street rule packs: one-tip-one-hand, wall out, LBW on/off, last man batting, ball type. Default Laws: **MCC 2026 Laws** (in force from October 2026) [F] — `05-`.

### 3.4 Volleyball
- **Invisible net (no-net mode):** a phone at the sideline, level at net height and in line with the net. For a level camera, every point at camera height lies on the horizon line at any distance (Hoiem et al.) [F]. Static phone tilt error is about 0.9° pitch / 0.6° roll (Elias & Maas 2020) [F], about 5–8 cm at 5 m [derived] — `06-volleyball.md`. A second phone at the far end judges its half. Net height is a setting (2.43 m men, 2.24 m women, shooting-volleyball heights differ) [F].
- **Real-net mode:** a phone on the net senses touches; the camera checks player vs ball, because a ball touching the net is legal, including on the serve (FIVB Rule 10.2) [F].
- **Lines and antenna:** tapped-in virtual lines for in/out; the antenna needs a third view [derived].
- **Counting:** four touches, rotation, sideout, rally scoring. Block touch and double contact go to review.

### 3.5 Basketball (half-court and 3x3)

| Phone | Instant | Review |
|---|---|---|
| Rim phone | Made / missed | Goaltending |
| Arc phones | 2 vs 3 points on a virtual arc, 3x3 clear-the-ball ("neither foot inside or on the arc" [F]), 3-second count | Travelling / gather, double dribble, carry |
| Sideline phone | Ball bounced out of bounds | Last touch, player stepped out |
| Hub | Score, game clock, shot clock (12 s 3x3) with reset on rim touch, shot before buzzer | Foul counter with replay |

Last touch, travelling and fouls are review-only: the NBA is testing a sensor ball because cameras miss touches, and FIBA does not allow travel challenges [F] — `07-basketball.md`.

### 3.6 Broadcast layer
- **Spoken calls:** recorded human clips.
- **Commentary:** templates driven by the calls, spoken by on-device voices in Indian languages (AI4Bharat VITS-Rasa-13: 13 languages, about 150 MB, CC-BY-4.0 [F]); an optional small on-device LLM adds colour from structured match data. Templates first because LLMs made 3,312 factual errors over 180 NBA summaries, cut 65–69% with JSON input [F] — `09-broadcast-experience.md`.
- **Scoreboard and clocks** on every phone; **TV** output; **highlights** cut on the phones from known events; **player stats** across matches.

### 3.7 Practice mode
Drills tied to calls from real matches (front-foot drill after no-balls, serve-height drill on the invisible net, shooting-form and free-throw drills) and sport-based motion games on a TV. Generic camera batting and fitness games are not claimed as new: RallyCade (100K+ downloads) and Shadow Cricket already exist in India [F/S] — `10-training-and-market.md`.

## 4. Non-goals
- DSS does not replace a human umpire for review calls; it shows evidence and a confidence band.
- No claim of verdict-grade LBW accuracy: no published phone or two-camera LBW accuracy was found [F] — `05-`.
- No automatic foul calls; no detection of illegal bowling actions (phone pose error of about 8–10° [S] is too close to the 15° limit) — `10-`.

## 5. Competition (evidence)

| Product | What it does | Difference |
|---|---|---|
| Hawk-Eye / pro DRS | 6–10 dedicated cameras (sources conflict on count and fps) | Players' own phones |
| Fulltrack AI | One phone, LBW-focused, server processing, Darwin trial 2026 | Several phones, every call, offline |
| Genius Sports "Dragon" | 28+ iPhones per Premier League stadium for offside [F] | A few players' phones, minute setup |
| UMP | Backyard DRS; second device as "Audio Recorder"; listing last updated ~2021 [S] | Full umpiring team + broadcast layer |
| eyes3, SwingVision, Line Umpire | Phone line calling (racquet sports; eyes3 claims volleyball) | Invisible net, cricket, multi-phone fusion |
| HomeCourt, SportsVisio | Phone basketball make/miss and stats; no violation calls | Clocks, virtual lines, review for violations |
| CricHeroes | Scoring, text AI commentary, paid highlights needing a pro stream | Camera-driven scoring, offline spoken commentary, on-phone highlights |
| US7771295 (2008, lapsed 2018), Goodminton (Devpost) | Laser virtual tennis net; claimed virtual badminton net | Phone-only invisible net using the gyroscope horizon |

Novelty wording supported by the research: "first phone-only invisible net for volleyball we found", and "no consumer product found that fuses a few user-owned phones into one decision for grassroots cricket and volleyball". Neither is proven absent (patent search incomplete) — `06-`, `10-`.

## 6. Business model (design intent)
- Free for street games.
- Paid for turfs, tournaments, academies (venue plan, tournament pass, seats).
- Highlights and stats as the sharing loop.

Reference figures: CricHeroes FY25 revenue ₹11.27 cr, loss-making [F]; SportVot about 100K matches streamed and about ₹19 cr FY26 revenue [F, SELF]; PlayReplay tennis line calling about USD 3,200 per court per year [F] — `09-`, `10-`.

## 7. Success metrics (targets, to be measured)
- Instant-call latency on every phone under 0.5 s (estimated 80–200 ms from component figures, not measured end to end — `08-`).
- Agreement with manual frame-by-frame review on our own test clips, per call type, with UNSURE allowed.
- Invisible-net error at 5 m and 10 m against a measured reference height.
- Setup time under 60 s.

## 8. Open questions
See `research/00-validation-notes.md` ("Open gaps after round 2").
