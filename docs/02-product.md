# 02 · Product — PocketDRS

**PocketDRS (Pocket Decision Review System)** is a phone-only, on-device AI umpire for grassroots sport. Put a phone on a tripod, map the crease or court once, and get a reviewed decision — verdict, confidence and slow-motion replay — in seconds.

> Status: pitch stage. Everything below is the intended product; nothing is built yet.
> For competitor and market evidence see `research/`.

## 1. Problem

- Professional review tech uses **6–10 dedicated high-speed cameras** (about 340 fps) and is reported to cost around **₹10 lakh per match day** in Indian domestic cricket. India's domestic cricket is only now discussing wider DRS use because of cost.
- Grassroots sport is huge — **4.87M matches and 12.4M active players scored on a single app in 2025** (CricHeroes, company-reported), and tennis-ball (gully) matches outnumber leather-ball matches about **2.5 : 1** — but it has **no review technology**. Close calls end in arguments.
- Almost everyone already carries a capable camera: **620M+ smartphone owners in India**.

(Sources listed in §10.)

## 2. Users

| User | Need | Willingness to pay |
|---|---|---|
| Street / gully players | Settle close calls fairly, fun replays | Free |
| Box-cricket / turf venues | Differentiate their venue; replays as a feature | Paid (per venue) |
| Amateur, college & corporate leagues | Fair decisions, shareable highlights | Paid (per tournament) |
| Schools & academies | Coaching aid, fair practice matches | Paid (per seat) |
| Basketball courts & clubs | Shot stats, violation review | Paid |

**Primary persona for the pitch:** a turf/league organiser who runs weekend tournaments and wants fewer disputes and more shareable moments.

## 3. Solution — Map → Track → Call

1. **Map** — tripod the phone side-on; tap the crease ends (cricket) or rim / court lines (basketball) once.
2. **Track** — the phone records a high-frame-rate rolling buffer. On appeal, it detects ball, bat, stumps, rim and players and tracks them frame by frame.
3. **Call** — the rules engine finds the decisive frame and outputs **OUT / NOT OUT / UNSURE** (or MADE / MISSED, TRAVEL), with a confidence score and a slow-motion replay with the line overlaid. The human umpire confirms.

Optional **second phone** covers hidden angles (occlusion) and, later, enables 3D tracking.

## 4. Features and scope

### Cricket (review zone: stumps + crease)

| Call | How | Scope |
|---|---|---|
| Front-foot no-ball | Bowler's front-foot landing frame; is part of the foot behind the popping crease? | **MVP** |
| Run-out | Bail-break frame; is bat or foot grounded behind the crease? | **MVP** |
| Stumping | Same as run-out, keeper's side; keeper/batter often occlude the view | Stretch |
| LBW | Needs ball trajectory from 2+ calibrated phones | Roadmap |
| Edges / catches | Audio + vision; hard | Not claimed |

### Basketball

| Call | How | Scope |
|---|---|---|
| Make / miss + shot chart | Ball enters the rim zone from above and exits below; shot location from court map | **MVP** |
| Travelling | Steps counted (pose) while the ball is held. No shipping product, public dataset or validated paper found — we'd be first, but it's experimental | Stretch (beta) |
| Double dribble | Two-hand hold followed by a new dribble | Roadmap |
| Contact fouls | Too subjective | Not claimed |

### Roadmap sports
- **Invisible net** — badminton and volleyball line/net calls (shuttle tracking is hard; needs better cameras).
- **Kabaddi / kho-kho** line calls.
- Hockey, table tennis — not claimed (small, fast objects).

### Product features
- One-tap appeal → replay in seconds.
- Replay with overlay: crease line, foot/bat marker, decisive frame number.
- Confidence score and **UNSURE** state.
- Match log; **shareable replay clips** (growth loop).
- Optional TV output for venues (HDMI or a small Android TV companion app).
- Works offline; video stays on the device unless the user shares it.

## 5. Non-goals (what we won't claim)
- Not an official umpiring system; it assists a human decision.
- No full ball-tracking/LBW from a single phone.
- No subjective foul calls.

## 6. Competition and differentiation

Validated highlights (full detail in `research/01-…` and `research/02-…`):

| Product | What it is | Gap PocketDRS fills |
|---|---|---|
| Hawk-Eye (pro DRS) | 6–10 dedicated cameras, ~₹10 L per match day (reported) | Cost and hardware |
| Khel.ai, V6 Sports | League DRS with installed cameras; Khel.ai processes in the cloud; claims no-ball/run-out automation | Needs installation; not for gully/turf games |
| **Fulltrack AI** (Harvard-founded) | Single-phone cricket ball tracking; LBW review trial in Darwin (2026); DRS processed on servers (~90 s) | **Closest competitor.** LBW-focused, cloud-processed, cricket-only. We lead with on-device no-ball / run-out and multi-sport |
| UMP | Backyard DRS app, needs 2 devices; listing last updated ~2021 | Appears dormant |
| HowzApp | New single-video LBW app (2026) | LBW only, unproven |
| HomeCourt, SportsVisio, ShotAI | Phone basketball make/miss and shot tracking | No violation calls, basketball-only |
| SwingVision, Line Umpire, eyes3 | Phone line calling for tennis/pickleball (SwingVision reports 97% within 10 cm, company figure) | Proves single-phone officiating works; not cricket/basketball |

**Positioning:** don't lead with LBW (Fulltrack owns it and it's the hardest call). Lead with **on-device, offline no-ball + run-out review with explainable replay and confidence**, plus basketball. The phone-DRS idea itself isn't new, so execution, honesty (UNSURE) and India's gully/turf market are the moat.

## 7. Business model
- **Free** for casual games (limited reviews per match, watermark on clips).
- **Venue plan** for turfs/box cricket (unlimited reviews, TV display, branding).
- **Tournament pass** for leagues and corporate events.
- **Academy/school seats**.
- Later: sponsored highlight clips, integrations with scoring apps.

## 8. Success metrics (for the hackathon and beyond)
- No-ball / run-out verdicts agree with manual frame-by-frame review (target ≥ 90% on our test clips; UNSURE allowed).
- Make/miss accuracy vs manual count (target ≥ 95%).
- Appeal → verdict time under 10 seconds on device.
- % of appeals answered confidently vs UNSURE.

## 9. Hackathon plan (30 hours)

| Hours | Work |
|---|---|
| 0–5 | Capture (CameraX high-speed), crease/court mapping |
| 5–13 | Cricket: no-ball + run-out (+ stumping) |
| 13–21 | Basketball: make/miss + shot chart (travelling beta if time) |
| 21–26 | Replay + verdict UI, overlays |
| 26–30 | Testing on real clips, demo rehearsal |

**Live demo:** a judge oversteps → NO BALL replay; a run-out → frame + line → verdict; a shot → MADE/MISSED + chart.

## 10. Sources
- Decision Review System — Wikipedia (Hawk-Eye: 6 cameras, 340 fps): https://en.wikipedia.org/wiki/Decision_Review_System
- Kerala Cricket League Hawk-Eye, 6–10 cameras (Onmanorama, Aug 2026): https://www.onmanorama.com/sports/cricket/2026/08/07/kerala-cricket-league-hawk-eye-upgrade.amp.html
- DRS cost and BCCI domestic plans (The Week, Dec 2025): https://www.theweek.in/news/sports/2025/12/29/drs-in-domestic-cricket-bcci-holds-preliminary-discussions-in-apex-council-meeting.html
- CricHeroes — Indian grassroots cricket landscape: https://medium.com/cricheroes/indian-grassroots-cricket-landscape-part-2-f77992817e31
- Smartphone owners (afaqs, Nielsen-linked): https://www.afaqs.com/news/mktg/nielsen-report-tracks-shift-toward-deeper-digital-engagement-in-india-11810111
- India smartphone shipments 2025 (IDC): https://www.idc.com/resource-center/press-releases/india-smartphone-market-2025-2026/
- ICC fan survey via SBS: https://www.sbs.com.au/language/hindi/en/podcast-episode/cricket-has-over-1-billion-fans-90-in-the-indian-subcontinent-icc-survey/0kk1yaifv
- BBC/Kantar women's cricket participation (ThePrint): https://theprint.in/sport/sharp-increase-in-indian-womens-participation-in-cricket-new-study/2878087
- UMP backyard DRS app (App Store): https://apps.apple.com/au/app/ump/id1459216013
- CricHeroes 2025 numbers: https://blog.cricheroes.com/?p=11809
- Fulltrack AI DRS trial (ITWire): https://itwire.com/business-it-news/data/how-s-that-ai-umpiring-in-grassroots-cricket-isn%E2%80%99t-just-about-fairness-%E2%80%94-it%E2%80%99s-a-glimpse-of-sport%E2%80%99s-digital-future
- Khel.ai (Sports Digest): https://sportsdigest.in/khel-ai-cloud-based-drs-cricket-technology/229220/amp/
- SwingVision line calling (Tennis.com): https://www.tennis.com/news/articles/fair-play-swingvision-puts-its-electronic-line-calling-to-the-test-in-tournament-play
