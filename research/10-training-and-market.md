# DSS research note 05: Training mode (Part A) and platform market, business, competition (Part B)

Compiled 2026-12-15. This note adds to 01, 02 and 04 in `pocketdrs/research/` and does not repeat them. Where those files are wrong or out of date, this note says so under "Corrections".

Tags: **[F]** = page or API record fetched and the figure read there. **[S]** = figure seen only in a search-result summary; re-check before putting it on a slide. **[SELF]** = claim by the company itself. "Not found" means searched and not found.

Method caveat: the shared web-search budget for this session ran out partway through Part B. The items listed under "Open gaps" were not searched, or were searched only once. App Store figures come from Apple's public iTunes lookup API (fetched JSON).

---

## 1. Summary

**Training mode is NOT novel as a concept. Direct competitors are live right now.**
- **RallyCade Cricket & Pickleball (MysticoAI)** is a phone-camera + TV cricket batting game. The phone sits below the TV, reads your stance and swing, and casts the stadium via Chromecast/Google TV/HDMI. It has fast and spin bowling, a Nets mode with a "coach's verdict", room-code multiplayer up to 11-a-side, Hindi/English commentary, offline solo play and on-device camera processing. Play Store: 100K+ downloads, 4.6 stars from 341 reviews, updated 14 Dec 2026, freemium (3 innings/day free, then "RallyCade Unlimited" subscription) [F]. A reviewer calls it "just launched" [F]. It is aimed squarely at Indian users.
- **Shadow Cricket (ServeBot LLC)** is a camera-controlled batting game with an "Indian Shadow League". Android figures: about 250K downloads, 4.73 stars from about 5.3K ratings, launched April 2026 [S, third-party tracker]. iOS: 4.9 stars from 15 ratings [S].
- **Nex Playground** (from NEX Team, the HomeCourt/Active Arcade maker) proves the camera-motion-game category at scale in the US. It sold over 650K units in 2025 [S, SELF] and 635K+ by 21 Dec 2025 (about 800K lifetime) [F]. Price $249 (promotions $199), Play Pass $89/yr [F]. It raised a $150M Series E (equity + debt) in Sep 2026 and is approaching 1M subscribers [S, SELF]. Expansion plan: Europe in 2026, then "select Asian markets" [F]; India was not mentioned. It needs its own console (camera box), not a phone.
- Volleyball jump and skill apps already exist, e.g. VolleyVision (AI video analysis, 138 ratings on the US store, updated 11 Dec 2026) [F] and Jump Higher (live camera jump height, standing and approach jumps) [F]. No product was found that does live volleyball approach/block reaction games on a TV.

**Where DSS training mode could still differ (unverified white space):** bowling-action reps, footwork/reaction drills, volleyball block/approach reaction games on TV, and tying training to the same profile and data as officiated matches. Nothing found combines officiating and home training in one product. That is an integration claim, not a technology claim.

**Evidence base is decent for fitness, weak for skill transfer.**
- Exergames raise physical activity moderately: Hedges g = 0.525 (95% CI 0.322-0.728), 19 RCTs, I² = 87.7% (Moller et al., JMIR 2023) [F]. A newer RCT-only review finds smaller effects (Li et al., JMIR 2025, 20 RCTs) [F]: PA SMD 0.19 (0.05-0.33), MVPA SMD 0.48 (0.12-0.85), steps SMD 0.54 (0.13-0.94).
- Phone video jump height is well validated (My Jump meta-analysis of 21 studies: "nearly perfect" reliability, no significant difference from criterion methods [F]; beach volleyball study ICC 0.85, LoA -4.10 to 4.74 cm vs force plate [F]).
- Transfer from virtual/video training to real sport performance is **not established** (systematic reviews say far-transfer testing is mostly missing) [S].

**Platform market:**
- **Phones for officiating at pro level now exist.** Genius Sports "Dragon" uses at least 28 iPhone 14+ per Premier League stadium, at up to 200 fps, for semi-automated offside, with a human making the final call [F]. It went live in Matchweek 32, April 2025 [S]. "Multi-phone officiating" is therefore not a novel idea. DSS's claim must be narrower: a **consumer-owned, ad-hoc, few-phone, grassroots, multi-sport** system.
- No phone DRS for gully/tennis-ball cricket was found among Indian scoring apps, and no rate card for renting DRS at tennis-ball tournaments in India was found.
- Willingness-to-pay anchors found: CricHeroes per-match streaming about ₹199 (2023, [S]) and US$2.49 "Live Stream 1st Match" on the US store [S]. PlayReplay tennis line-calling costs about $3,200 per court per year [F]. Turf hourly rates: ₹600-1,500 (Pune) [S], ₹800-2,500 (Gurgaon) [F, Playo blog FAQ], and ₹1,000/hr in a model P&L [F].
- Indian comparables are small: CricHeroes FY25 revenue ₹11.27 cr, loss-making, about ₹27 cr raised in total [F, third-party profile]. SportVot raised ₹32.7 cr in Apr 2026 [F]. Stupa raised ₹28 cr in May 2024 [S]. KhiladiPro raised about $1M in Jun 2025 [F]. Machaxi raised $1.5M [S]. LightFury raised $11M in Apr 2026 [S].

---

## 2. Part A: Training mode (phone camera + TV)

### 2.1 Existing products

| Product | Maker | Hardware | What it does | Price | Traction / status | Tag |
|---|---|---|---|---|---|---|
| **RallyCade Cricket & Pickleball** | MysticoAI | 1 Android phone below TV + Chromecast/Google TV/HDMI | Camera batting vs pace and spin (bouncers, yorkers, googly); Nets with coach verdict; daily chase; World Cup; multiplayer rooms up to 11-a-side; Hindi/English commentary; offline solo; frames processed on-device | Free 3 innings + 2 friend matches/day; monthly/yearly subscription; rewarded ads | 100K+ downloads; 4.6 stars from 341 reviews; updated 14 Dec 2026; reviewer: "just launched", "misreading shots… finger movement interpreted as a shot" | F (Play Store) |
| **Shadow Cricket AI / "Shadow Cricket - You Are Him!"** | ServeBot LLC | 1 phone | Camera shot detection plus physics swing engine; Quick Play (offline), Campaign; Indian (10 teams) and Pakistan (8 teams) Shadow Leagues | Free (IAP unknown) | Android about 250K downloads, about 1.5K/day, 4.73 stars from 5,257 ratings, Android launch Apr 2026 (AppBrain); apkcombo says 100K+; iOS 4.9 from 15 | S |
| **Nex Playground** | Nex (NEX Team Inc.) | Dedicated camera console + TV | Motion games for families; NHL partnership | $249 ($199 promo); Play Pass $89/yr | 635K+ sold in 2025 (by 21 Dec), about 800K lifetime [F]; 650K in 2025 [S, SELF]; 14% of US Black Friday week console sales [S]; $150M Series E Sep 2026, about 1M subscribers [S, SELF] | F/S |
| **Active Arcade** | NEX Team Inc. | Phone front camera; AirPlay/HDMI to TV | Casual body-controlled games | Free | US: 4.73 stars from 1,137 ratings; last update 19 Dec 2022 (v3.11), apparently dormant since Nex moved to the console | F (iTunes API) |
| **HomeCourt** | NEX Team Inc. | iPhone/iPad | Basketball shot tracking, dribble drills, vertical jump | Free + Plus | US: 15,204 ratings; last update 20 Jan 2022 (v3.34) | F (iTunes API) |
| **VolleyVision: Volleyball Coach** | OmnivexLabs LLC | Phone video (record/upload) | AI detects serve/pass/set/spike/defence; scores; drill library incl. blocking | Free + subscription for analysis | US: 4.5 stars from 138 ratings; released 27 Feb 2026, updated 11 Dec 2026 | F (iTunes API) |
| **Jump Higher: Basketball Coach** | Puranjan Mallik | Phone camera, live body tracking | Standing and approach jump height, hang time, takeoff speed, power | Free + subscription | US: 4.62 stars from 85 ratings; released 15 Dec 2025, updated 26 Oct 2026 | F (iTunes API) |
| **VertMax** | Deepstone Group Pty Ltd | Phone camera | Vertical jump measurement + programmes (volleyball, basketball) | Free | 2 ratings, v1.0 (Aug 2025) | F (iTunes API) |
| VolleyVital | unknown | iPad video | Swing analysis incl. "approach rhythm" | Free + IAP | not verified (App Store ID did not resolve) | S |
| My Jump 2/3 | Carlos Balsalobre-Fernández | Phone slow-mo video | Jump height from flight time | Paid app | Most-validated phone jump tool (see 2.2) | F (papers) |
| **MetaShot Smart Bat** | Metashot, Bengaluru | Sensor bat-handle + phone/TV (MHL connector) | Swing-controlled cricket game; practice, multiplayer, tournaments | Not on page | n/a | F |
| **KhiladiPro (KPro)** | KhiladiPro, Bengaluru | "Visual AI that runs on any smartphone" | Sports ability tests (cricket, badminton), school Olympiad | "Affordable", no figures | about $1M raised Jun 2025; "thousands of students"; targets 200,000 assessments in 2025 [F, SELF]. A YourStory snippet says 20,000+ kids [S] | F/S |
| Insane AI | Bengaluru | Phone front camera (21 body points) | Gamified home workouts | n/a | Seed about $873K-900K (pi Ventures) | S |
| cult.fit / Onyx | Cure.fit acquired Onyx (US) | Phone camera | Rep counting / two-way workouts | n/a | Acquisition (date not retrieved) | S |
| Smartan.ai, Fitlete, Zyoga, Natasha Health | India | Camera pose | Rehab / form / yoga | n/a | n/a | S |
| str8bat | Bengaluru | Bat sensor | Batting analytics; KL Rahul partnership | n/a | $3.5M Series A (date not seen); bridge round Jan 2026 | S |
| StanceBeam | Quick Logi Technologies, India | Bat sensor + app | Bat speed etc. | n/a | Last iOS update 27 Sep 2022 | F (iTunes API) |
| Fulltrack AI | MAIDEN AI Inc | 1 phone | Ball tracking, DRS (see 01). **No drills or home-training mode found** | see 01 | see 01 | S |

Not found: a phone + TV **bowling-action** training game, a volleyball **block/approach reaction** game on TV, a footwork/agility reaction game for cricket or volleyball on TV, and any Indian-built exergame platform with sport-skill modes besides RallyCade (maker's country not stated) and MetaShot (sensor, not camera).

### 2.2 Evidence

**Exergames and physical activity**
- Moller AC et al., "Active Video Game Interventions Targeting Physical Activity Behaviors: Systematic Review and Meta-analysis", JMIR 2023;25:e45243. 25 studies (1996-2020), 19 in the meta-analysis; overall PA **Hedges g = 0.525 (95% CI 0.322-0.728)**; I² = 87.7%. Snippet adds objective measures g = 0.586 vs subjective g = 0.301 [F for pooled; S for subgroups].
- Li SJ et al., "Exergame-Based Behavior Change Interventions for Promoting PA", JMIR 2025 (searched to Mar 2024). 20 RCTs, ages 7.5-79, n = 2,211; **PA SMD 0.19 (0.05-0.33); MVPA SMD 0.48 (0.12-0.85); steps SMD 0.54 (0.13-0.94)** [F].
- Zhao et al., Scientific Reports 2024: exergames in school PE improved PE learning, SMD = 0.45 (95% CI 0.27-0.63) [S].
- How to use this: "Exergames produce a small-to-moderate increase in activity." Do not claim fitness or skill outcomes for DSS itself.

**Sport-skill transfer**
- No systematic review of exergame-to-real-sport skill transfer was found. Michalski et al. 2019 (Frontiers in Psychology, PRISMA): more research is needed to show real-world transfer from virtual-environment training [S]. Football video-based training review 2022: helps anticipation and decision-making, but transfer and retention tests are lacking [S]. Off-court perceptual-cognitive training (2017 review, 16 studies): about 60% of training-specific measures improved [S].
- Pitch implication: frame training mode as **activity + engagement + rep counting**, not "makes you a better batter". Any skill claim needs a DSS pilot.

**Jump height from phone video**
- Gençoğlu C et al., "Validity and reliability of 'My Jump app'…: a meta-analytic review", Scientific Reports 2023 (DOI 10.1038/s41598-023-46935-x). **21 studies**; no significant difference in raw scores vs criterion methods; high correlation; "nearly perfect reliability" [F].
- Medeiros AIA et al., PeerJ 2024 (elite women beach volleyball, n = 11, on sand over a force platform): ICC 0.85 for jump height and flight time; ICC 0.64 for peak power; Bland-Altman LoA **-4.10 to 4.74 cm** [F].
- Applied Sciences 2024: a flight-time mode showed poor agreement (ICC 0.362, bias 12.4 cm) in one marker-displacement study [S]. Method and camera setup matter.
- Caveat: My Jump is flight-time from manually or automatically picked take-off and landing frames in slow-motion video. A live-pose estimate at 30 fps is a different method and is **not covered** by these validations.

**Bat speed / bowling action from pose**
- ICC rule: 15° elbow-extension tolerance, measured from upper arm horizontal to ball release (introduced 2005 after a review of about 130 bowlers) [S].
- Yeadon & King 2015 (Loughborough): marker method changes the elbow-extension estimate; RMS error 2° (pair-marker) vs 8° (triad) [S]. Even lab methods disagree by several degrees.
- Sutradhar et al., "Deep Learning Based Illegal Bowling Action Detection", arXiv 2610.07223 (5 Oct 2026): 62 videos of 11 bowlers; flags >15° change between shoulder frame and release frame; **no numeric accuracy given** [F].
- Pose accuracy vs motion capture: OpenPose MAE 9.7 ± 4.7° (athletic) and 9.0 ± 3.3° (sports movements), n = 5 (Sports Engineering 2024) [S]. MediaPipe/BlazePose about 8.57 ± 3.06° (Lafayette et al., secondary citation) [S]. Accuracy "degrades quickly" with camera angle (Dill et al.) [S]. AthletePose3D (arXiv 2503.07499): fine-tuning on athletic data cut error by over 69% [S].
- Implication: **phone pose error (about 8-10°) is in the same range as the 15° legality threshold.** DSS must not claim chucking detection. "Action consistency feedback" is defensible; a legality call is not.
- Bat speed from pose alone: no validation study found. Sensor products (StanceBeam, str8bat) exist for this.

### 2.3 Technical constraints

- **Fast movements:** no BlazePose validation under motion blur or at bat/arm-swing speeds was found [S]. Expect wrist and hand keypoints to fail at 30 fps during the swing. Coarse events (stance, trigger, swing occurred, jump take-off and landing) are realistic. Wrist-speed numbers are not.
- **Phone-to-TV latency:**
  - Chromecast screen-mirroring: about 260 ms measured in a 2014 DIY test [S]; vendor claim 100-300 ms [S, SELF].
  - Miracast: input lag up to 68 ms (3-4 frames at 60 Hz) per a patent [S]; about 60 ms per a 2013 article [S].
  - AirPlay: 10-50 ms per a vendor test [S, SELF].
  - Around 200 ms of input lag is "distracting" (Wikipedia, display/input lag) [S].
  - Implication: reaction games on Chromecast mirroring will feel laggy. Use a **Cast receiver app** (TV renders the scene itself; the phone sends only events) or HDMI, not mirroring. RallyCade offers Chromecast/Google TV/HDMI and reviewers of Active Arcade report "laggy" casting [S].
- **Room space in Indian homes:**
  - NSS 76th round (2018): average dwelling floor area 46.6 m² rural and 46.1 m² urban (all-India 46.4 m²) [S, MoSPI press note].
  - Builder/design sites: 2BHK about 600-1,200 sq ft; living room about 130-225 sq ft (e.g., 12'x15' about 180 sq ft) [S].
  - A full-body camera view at 2.5-3 m from the phone, plus a swing radius, fits only in larger living rooms. Shadow batting with a real bat indoors is a safety issue (RallyCade warns "keep clear space around you" [F]). Design for a 2 m x 2 m play zone, no-bat or soft-bat modes, and landscape framing.
  - One-room-household share: not found.

---

## 3. Part B: Market, impact, business and competition for the whole DSS platform

### 3.1 Competitors (officiating and adjacent), new items only (see 01/02 for the rest)

| Product | Company / country | Hardware | Sports | Officiating? | Price | Status | Tag |
|---|---|---|---|---|---|---|---|
| **Genius Sports "Dragon" SAOT** | Genius Sports (UK/US-listed) | ≥28 iPhone 14+ per stadium (ESPN: about 30), up to 200 fps, AI raises frame rate on likely offside | Football (Premier League) | Yes, offside; referee makes final call | B2B, not public | Live from Matchweek 32, Apr 2025 [S]; system described Aug 2024 [F] | F/S |
| **PlayReplay** | PlayReplay AB (Sweden) | 4 net-post cameras per court + courtside monitor | Tennis | Yes, line calls; ITF/ITA approved | about **$3,200 per court per year** after a USTA-funded pilot year (Edmond, OK, 25 Mar 2026) [F]; $3,500-4,500 per court per year [S]; raised $12M [S] | Live | F/S |
| **JustRef** | not verified | not verified | Football live; American football, basketball, hockey planned | AI referee | not found | Trend Hunter 13 Aug 2026; Product Hunt listing | S |
| CourtVision AI | Devpost student project | 1 phone on tripod | Basketball | Officiating + scouting | n/a | Prototype | S |
| HeyRef, Ref-ology, RefWatch | various | phone/watch | various | Referee tools (details not checked) | n/a | App/PH listings | S (titles only) |
| **Veo** | Veo (Denmark) | Own 180° AI camera | Football etc. | No (recording/analysis) | AU$1,799 camera + AU$80-275/month (AU store); DKK 7,499 + DKK 334-1,220/month | Live | S |
| Pixellot | Israel | Fixed camera | Multi | No | India pricing not found | Live | — |
| **SportVot** | India | Phone/production stack for streaming | 35+ sports | No (streaming, data) | B2B white-label OTT; pricing not disclosed | ₹32.7 cr Apr 2026 (IAN Alpha Fund lead); 500K+ matches captured, about 100K/yr, 30+ countries, "100M+ viewers" [F, SELF] | F |
| Gully Cricket / Gully Play / GULLY CRIX scorers | various, India | Phone | Cricket | No (scoring only; no DRS/AI review) | Free | Updated Nov 2026 | S |
| MTC Live (Maharashtra Tennis Cricket Live) | YouTube channel/service | Multi-camera + LED wall | Tennis-ball cricket | No, streaming only | not found | Active | S |

**Multi-phone officiating search result:**
- Pro level: Genius Dragon (dozens of iPhones).
- Consumer level: Line Umpire (tennis, up to 8 devices, one line each; see 02).
- No consumer product was found that fuses **several user-owned phones into one synchronized multi-angle decision** for cricket or volleyball. That remains DSS's defensible novelty. The "phones as officiating cameras" idea is not novel.

### 3.2 India volumes (additions to 04)

- **Volleyball:**
  - No national participation count found (VFI figures not found).
  - Isha Gramotsavam 2026 (volleyball for men, throwball for women): 80,000+ participants from 40,000+ villages, 7,000+ teams, about 15,000 women, ₹1 cr prize pool, 10 states + 1 UT [F]. This is a useful proxy for rural organised volleyball.
  - Prime Volleyball League S4 (Oct 2025): 239M views across TV + YouTube [S, SELF]; S2: 206M cumulative [S, SELF].
  - State-level tournament in Badlapur (Maharashtra): ₹23.35 lakh prize pool [S].
- **Tennis-ball cricket events:**
  - ISPL S3 (T10, Surat, Jan-Feb 2026): ₹5.92 cr prize pool [S].
  - President Cup India 2026 (Thane): ₹1 cr prize, 16 state teams [S].
  - NaMo Tennis Ball Cricket League 2026 finals: ₹21 lakh winner prize [S].
  - **Team entry fees for local tournaments: not found.**
- **Turf pricing:**
  - Pune ₹600-1,500/hr (May 2026 city guide) [S].
  - Gurgaon ₹800-2,500/hr (Playo blog, 31 Mar 2026) [F]; one Gurugram venue ₹1,200/hr [S].
  - Model P&L (calcguru.in, Dec 2026): setup ₹23-50 lakh per box of about 7,500 sq ft excluding land; assumes ₹1,000/hr incl. GST and 250 booked hrs/month (₹2.5 lakh/month gross); break-even about 216 hrs/month; surplus about ₹26,864/month [F]. This explains why turfs have thin margins and are price-sensitive for add-ons.
  - National turf count: still not found (see 04).
- **Smartphones and high-fps capability:**
  - Premium (>₹30,000) = **22% of 2025 shipments** (Counterpoint) [S].
  - Q3 2026: sub-₹20,000 shipments fell 47% YoY; market fell 20% YoY (Counterpoint, 23 Oct 2026) [F]. Q3 2026 brand shares: Samsung 17%, vivo 16%, OPPO 12%, Xiaomi 12% [F].
  - iPhone 16 was India's top-selling model in 2025 (about 6.5M units Jan-Nov) [S]. It records 1080p at 120/240 fps (GSMArena spec) [F].
  - Budget best-sellers: Redmi 14C 5G records only 1080p@30 fps per Xiaomi spec [S]; vivo Y29 5G is 1080p@30, with one comparison site claiming 240 fps slo-mo [S, conflicting].
  - **No source gives the share of Indian users whose phones can capture 120/240 fps.** Our rough reading: premium phones (about 22% of 2025 shipments, and much less of the installed base) almost all do. Many budget phones offer a "slow-mo" mode only at 720p, or not at all, and camera-app slow-mo is often not accessible to third-party apps. This is an inference, not a source.

### 3.3 Willingness to pay

- **DRS rental for tennis-ball tournaments: no service and no price found** (two searches; results were only BCCI/pro DRS, Khel.ai and V6 with no public pricing). This is either a real gap or the market is informal (Instagram/WhatsApp vendors not indexed). It needs primary research: call 5-10 organisers.
- **Streaming:**
  - CricHeroes about ₹199 per match (2023 article and an undated Money9 piece) [S]; Pro ₹699/month (undated) [S].
  - US App Store: "Live Stream 1st Match" $2.49, Pro monthly $9.99 [S]; UK £1.99 [S].
  - CricHeroes Pro Infinity includes 5 free streams, Pro Annum 2 [S].
  - FanCode sells match/tournament passes for domestic events (no prices seen) [S].
- **Officiating benchmarks:**
  - PlayReplay about $3,200 per court per year [F].
  - SwingVision about $10 per match in USTA tests (see 02).
  - Pro DRS ₹9-13 lakh per match day (see 04).
- **Turf economics:** see 3.2. An add-on at ₹1,000-2,000/month equals 1-2 booked hours. That is plausible only if it brings in bookings (leagues, highlights).

### 3.4 Funding and traction of comparables (India 2024-2026 unless noted)

| Company | What | Round | Date | Tag |
|---|---|---|---|---|
| CricHeroes | Scoring/streaming | Series B1 (undisclosed), total about ₹27 cr; FY25 revenue ₹11.27 cr (FY24 ₹10.15 cr), loss-making; valuation about ₹133 cr (unverified) | Aug 2024; profile Sep 2026 | F (third-party profile) |
| SportVot | Grassroots streaming | ₹32.7 cr, IAN Alpha Fund lead | 29 Apr 2026 | F |
| Stupa Sports Analytics | AI analytics (TT, badminton) | ₹28 cr pre-Series A (Centre Court Capital, PeerCapital) | May 2024 | S |
| KhiladiPro | Phone visual-AI athletic tests | about $1M (Shastra VC, MGA Ventures) | Jun 2025 | F |
| Machaxi | AI badminton coaching centres | $1.5M (Rainmatter, Prakash Padukone) | 2025-26 | S |
| LightFury Games | Cricket video game | $11M pre-Series A (Blume, V3, MIXI, Times Internet; Dhoni, Bumrah) | Apr 2026 | S |
| KheloMore | Venues + academies | $2M pre-Series A | date not seen | S |
| str8bat | Bat sensor | $3.5M Series A; bridge round Jan 2026 | S |
| SportzEngage (CricIQ) | AI cricket analytics | Angel (Parthiv Patel), undisclosed | Oct 2025 | S |
| Insane AI | Camera fitness | about $873K-900K seed (pi Ventures) | date not seen | S |
| Nex (global benchmark) | Motion console | $150M Series E (Baillie Gifford, BAI; NBA, Logitech) | Sep 2026 | S |
| Khel.ai | Cloud DRS | **Funding not found** | — | — |

Reading: Indian grassroots sports-tech rounds are mostly ₹8-35 cr. The best-known grassroots cricket app makes about ₹11 cr a year in revenue after about 10 years. Business viability slides should assume small B2C ARPU and lean on B2B (tournaments, turfs, leagues) or brand sponsorship.

---

## 4. Combined competitor table (threat to DSS novelty)

| Threat | Overlaps DSS on | Does NOT do | Threat level |
|---|---|---|---|
| RallyCade | Phone camera + TV cricket game, India focus, Hindi commentary, multiplayer, offline, on-device | Officiating; volleyball; bowling-action training; footwork | **High for training mode** |
| Shadow Cricket | Camera batting game, India league | TV-first design (not verified), officiating | Medium-high |
| Nex Playground | Camera motion games on TV, family fitness | Phone-only; India; cricket/volleyball officiating | Medium (category leader, could enter Asia) |
| Genius Sports Dragon | Multi-iPhone officiating with high fps and AI | Consumer/grassroots, cheap, ad-hoc phones | **High for "multi-phone officiating" novelty wording** |
| Line Umpire / SwingVision / eyes3 / PlayReplay | Phone or camera line calls (eyes3 includes volleyball) | Cricket; multi-phone fusion (Line Umpire = 1 line per phone) | Medium |
| Fulltrack AI | Phone cricket DRS (LBW) | No-ball, run-out, multi-sport, training mode | High (see 01) |
| CricHeroes / SportVot | Distribution to tournaments, streaming monetisation | Officiating | Medium (distribution) |
| VolleyVision / Jump Higher | Volleyball AI feedback, phone jump height | Officiating, TV games | Low-medium |
| KhiladiPro | Phone visual-AI tests in schools | Officiating, games | Low (possible partner) |

---

## 5. Corrections or updates to earlier notes

1. **02 says "No product found does phone multi-device officiating" only implicitly.** Add Genius Sports Dragon (≥28 iPhones per stadium, live in the Premier League since Apr 2025) as proof that the multi-phone idea exists at pro level.
2. **02: HomeCourt "maintenance activity unverified".** Confirmed via iTunes API that the last update was 20 Jan 2022. Active Arcade's last update was 19 Dec 2022. NEX Team's focus moved to the Nex Playground console ($150M raised in Sep 2026). HomeCourt is low risk; Nex is the active company.
3. **01 "Everything found is cricket-only" / "multi-sport" gap.** RallyCade is cricket + pickleball, a camera game, not officiating. eyes3 already covers volleyball line calls (in 02). The multi-sport officiating gap still holds for cricket + volleyball together.
4. **04 sizing (turf price ₹2,000/month).** Turf P&L data (about ₹27K/month surplus on ₹2.5 lakh gross) suggests ₹2,000/month is about 7% of a typical turf's surplus. It is feasible only if tied to revenue (leagues, highlights, more bookings).
5. **01 StanceBeam "current status unverified".** iOS app last updated 27 Sep 2022 (13 ratings on the IN store). It looks dormant on iOS.

---

## 6. Open gaps (not found or not searched)

- Local tennis-ball / volleyball tournament **entry fees** in India: not found.
- **DRS rental services for tennis-ball cricket**, with prices: not found. Needs organiser calls or Instagram/YouTube search.
- **Share of Indian phones capable of 120/240 fps** that third-party apps can access: not found.
- National turf / box-cricket venue count, and Hudle/Playo venue counts for 2026: not searched (search budget ran out). 04 has older Hudle figures.
- Khelo India School Games participant numbers and school volleyball numbers: not searched (budget).
- Khel.ai funding: not found.
- Shadow Cricket India download share; RallyCade developer country and subscription price: not found.
- Chromecast **Cast SDK receiver-app** latency (as opposed to mirroring): not found. Measure it directly.
- BlazePose / MoveNet accuracy on cricket swings and volleyball approaches at 30 vs 120 fps: not found. Needs an in-house test.
- Exergame-to-sport-skill transfer review: not found (only VR/video-training reviews).
- One-room-household share (NSS 76th microdata): not computed.
- PVL / VFI grassroots volleyball participation: not found.

---

## 7. Sources

Part A, products
1. RallyCade Play Store - https://play.google.com/store/apps/details?id=com.slipspark.app&hl=en&gl=IN [F]
2. RallyCade BlueStacks page - https://www.bluestacks.com/campaign/com.slipspark.app/en [F]
3. Shadow Cricket AI (iOS) - https://apps.apple.com/app/id6762149793 [404 on fetch; S]; AppBrain https://www.appbrain.com/app/shadow-cricket-you-are-him/site.servebot.shadowcricket [timeout; S]; apkcombo https://apkcombo.com/shadow-cricket-you-are-him/site.servebot.shadowcricket/ [timeout; S]
4. Active Arcade - https://apps.apple.com/us/app/id1553158383 ; iTunes API https://itunes.apple.com/lookup?id=1553158383&country=us [F]
5. HomeCourt - iTunes API https://itunes.apple.com/lookup?id=1258520424&country=us [F]
6. VolleyVision - https://apps.apple.com/app/id6756837513 (iTunes API) [F]
7. Jump Higher - https://apps.apple.com/us/app/id6756271215 (iTunes API) [F]
8. VertMax - https://apps.apple.com/app/id6748640285 (iTunes API) [F]
9. StanceBeam - https://apps.apple.com/lc/app/stancebeam/id1435907313 (iTunes API) [F]
10. Nex Playground sales - https://respawn.outlookindia.com/gaming/gaming-news/nex-playground-console-nears-1-million-sales-ai-hardware-push [F]; BusinessWire CES 2026 https://www.businesswire.com/news/home/20260105396416/en/ [403; S]; Black Friday https://www.tweaktown.com/news/109244/ps5-tops-black-friday-console-sales-while-xbox-was-outsold-by-the-nex-playground/index.html [S]
11. Nex $150M - https://gamesbeat.com/nex-raises-150m-in-debt-and-equity-to-take-nex-playground-to-global-market-exclusive-interviews/ ; https://www.pocketgamer.biz/nex-raises-over-150m-to-take-nex-playground-global/ [S]
12. MetaShot - https://metashot.in/blogs/cricket-at-home/best-virtual-cricket-games-in-india-2026 [F]
13. KhiladiPro - https://cxotoday.com/media-coverage/visual-ai-sports-tech-startup-khiladipro-secures-1m-to-power-youth-fitness-athlete-development-across-india/ [F]; https://yourstory.com/2025/10/khiladipro-bridging-india-youth-sports-gap-fitness-accessible-school-children [S]
14. Insane AI - https://india.entrepreneur.com/en-in/finance/fitness-startup-insane-ai-raises-873000-in-seed-round-led/378615 [S]; Cure.fit/Onyx https://venturebeat.com/business/cure-fit-acquires-ai-body-tracker-onyx-to-enable-two-way-workout-videos [S]; Smartan https://india.entrepreneur.com/news/ai-powered-fitness-revolution-how-smartan-is-transforming/496643 [S]
15. str8bat - https://analyticsindiamag.com/ai-news/cricketer-kl-rahul-partners-with-str8bat-to-launch-ai-powered-batting-platform [S]; https://entrepreneur.com/en-in/news-and-trends/sportstech-platform-str8bat-bags-usd-35-mn-to/480739 [S]
16. Fulltrack - https://www.fulltrack.ai/ ; https://www.wisden.com/cricket-news/curious-about-ai-in-cricket-coaching [S]

Part A, evidence
17. Moller et al. 2023, JMIR - https://www.jmir.org/2023/1/e45243 ; PubMed 37191992 (abstract via Europe PMC API) [F]
18. Li et al. 2025, JMIR - https://www.jmir.org/2025/1/e62906 ; PMID 40779747 (Europe PMC) [F]
19. Zhao et al. 2024, Sci Rep (exergames in PE) - search snippet only [S]
20. Gençoğlu et al. 2023, Sci Rep, My Jump meta-analysis - https://doi.org/10.1038/s41598-023-46935-x (Europe PMC) [F]
21. Medeiros et al. 2024, PeerJ - https://peerj.com/articles/17387 (abstract via Europe PMC) [F]
22. Applied Sciences 2024 My Jump flight-time disagreement - https://doaj.org/article/3a8bcd32a59d43e59d7a124b1465381c [S]
23. Michalski et al. 2019 - https://www.frontiersin.org/articles/10.3389/fpsyg.2019.02159/full [S]; football VBT 2022 https://www.frontiersin.org/journals/human-neuroscience/articles/10.3389/fnhum.2022.945067/pdf [S]; off-court training 2017 https://link.springer.com/10.1007/s12662-017-0441-8 [S]
24. Illegal bowling detection, arXiv 2610.07223 - https://arxiv.org/abs/2610.07223 [F]
25. Yeadon & King 2015 - https://dspace.lboro.ac.uk/2134/18845 [S]
26. Pose validation: Sports Engineering 2024 https://link.springer.com/article/10.1007/s12283-024-00460-w [S]; arXiv 2406.15649 [S]; AthletePose3D https://arxiv.org/pdf/2503.07499 [S]

Part A, technical
27. Chromecast latency (2014) - https://www.androidpolice.com/2014/07/11/this-one-simple-trick-calculating-your-chromecast-screen-casting-latency-is-as-easy-as-pulling-out-your-camera/ [S]; EZCast https://ezcast.com/blog/2387/airplay-latency [S, SELF]; Miracast patent https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/9497506 [S]; PC Gamer https://www.pcgamer.com/wifi-alliance-updates-wireless-display-spec [S]; Wikipedia Input lag https://en.wikipedia.org/wiki/Input_lag [S]; Screencast study https://www.iis.sinica.edu.tw/~swc/pub/screencast_performance_in_the_wild.html [S]
28. NSS 76th round housing - https://mospi.gov.in/sites/default/files/press_release/Press+Note_Report+No+584_DWS_76th%20Final.pdf [S]
29. Room sizes - https://www.squareyards.com/blog/what-is-2-bhk ; https://www.coohom.com/article/standard-room-size-in-india-complete-guide-for-homeowners [S]

Part B
30. Genius Sports Dragon - https://9to5mac.com/2024/08/14/dozens-of-iphones-will-be-used-to-detect-offside-rule-breaches-in-soccer-matches/ [F]; ESPN https://www.espn.com/soccer/story/_/id/44038727/ [S]
31. PlayReplay Edmond - https://www.usta.com/en/home/stay-current/missourivalley/oklahoma/edmond-center-court-playreplay-electronic-line-calling-system.html [F]; PlayReplay $12M https://www.pulse.bot/ai/deals/playreplay-raises-12m-to-expand-electronic-linecalling-tech-66e79cac-c42c-4c9a-8ee5-292e6499727e/ [S]
32. JustRef - https://www.trendhunter.com/trends/justref [403; S]; https://www.producthunt.com/products/justref [S]
33. Veo pricing - https://au.shop.veo.co/ ; https://dk.shop.veo.co [S]
34. SportVot - https://startuptalky.com/news/sportvot-raises-inr-32-7-cr-led-by-ian-alpha-fund-to-scale-ai-powered-sports-streaming-across-30-countries/ [F]; https://india.entrepreneur.com/business-news/sports-tech-startup-sportvot-secures-inr-32-7-cr-funding-led-by-ian-alpha-fund [S]
35. CricHeroes financials - https://www.indianstartuptimes.com/?p=28691 [F]; streaming price https://medium.com/cricheroes/want-a-tv-like-experience-for-your-local-cricket-tournaments-start-online-live-streaming-8871d9e23390 [S]; https://money9.com/news/trending/heres-how-3-friends-turned-a-small-idea-into-a-business-of-rs-65-crore-87037.html [S]; App Store IAP https://apps.apple.com/us/app/cricheroes-cricket-scoring-app/id1222844050 [S]
36. Stupa - https://inc42.com/buzz/stupa-sports-analytics-nets-inr-28-cr-to-offer-ai-solutions-to-sports-federations [S]
37. Machaxi - https://www.outlookbusiness.com/start-up/investors/machaxi-raises-15-million-to-scale-ai-powered-badminton-coaching-across-india [S]; LightFury https://www.businesstoday.in/technology/story/ms-dhoni-jasprit-bumrah-back-lightfury-games-in-11-million-round-bet-big-on-ecricket-527026-2026-04-23 [S]; KheloMore https://inc42.com/buzz/sportstech-platform-khelomore-bags-2-mn-to-launch-cricket-academies-offer-coaching-services [S]
38. Turf pricing - https://blog.playo.co/top-box-cricket-grounds-in-gurgaon [F]; https://calcguru.in/how-to-start-a-box-cricket-turf-business-in-india/ [F]; Pune https://discover.lyfskills.com/facilities/pune/city_guides/best-cricket-facilities-pune [403; S]
39. Isha Gramotsavam 2026 - https://telanganatoday.com/isha-gramotsavam-to-unite-80000-rural-athletes-across-india [F]
40. PVL viewership - https://www.tribuneindia.com/news/business/prime-volleyball-league-sets-new-viewership-benchmark-for-emerging-sports-leagues-s4-records-239-million-views/ [S]; Badlapur https://www.freepressjournal.in/amp/sports/maharashtra-badlapur-hosts-grand-state-level-volleyball-tournament-with-2335-lakh-prize-pool [S]
41. Tennis-ball events - ISPL https://www.outlookindia.com/sports/cricket/indian-street-premier-league-season-3-prize-pool-announced-check-details ; President Cup https://www.freepressjournal.in/sports/thane-tcsfi-to-launch-president-cup-india-2026-with-1-crore-prize-on-march-31 ; NaMo league https://www.uniindia.com/north-india/sports-tennis-cricket-haryana/193135 [all S]
42. Smartphones - Counterpoint Q3 2026 https://www.counterpointresearch.com/en/insights/india-smartphone-market-slumps-20-yoy-in-q3-sub-inr-20000-shipments-nearly-halve [F]; 2025 premium share https://www.gsmarena.com/counterpoint_1_in_5_smartphones_shipped_in_india_in_2025_were_premium_models-news-71366.php [S]; iPhone 16 top seller https://www.businesstoday.in/technology/news/story/iphone-16-is-indias-highest-selling-smartphone-of-2025-report-508434-2025-12-29 [S]; iPhone 16 specs https://www.gsmarena.com/apple_iphone_16-13317.php [F]; Redmi 14C specs https://www.mi.com/global/product/redmi-14-c/specs [S]; vivo Y29 https://gadgets.beebom.com/compare/vivo-y29-5g-vs-redmi-15c-5g [S]
43. Gully cricket scorers - https://play.google.com/store/apps/details?id=org.gullycricket.app&hl=en_US ; https://play.google.com/store/apps/details?id=com.mycompany.gullyplay&hl=en-US [S]
44. MTC Live - https://www.youtube.com/channel/UC1g6twNijvRvScuH1ImFNLw/videos [S]
