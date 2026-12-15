# DSS ("DRS for Street Sports"): basketball calls, research pass 06

Research date: 2026-12-15. This pass adds to `pocketdrs/research/02-basketball-and-multisport-competitors.md` (02), `03-technical-feasibility.md` (03) and `docs/03-architecture.md`. It does not repeat them. Where 02 and 03 already cover something (HomeCourt, ShotAI, Noah pricing, the UGM thesis, IRJET, YOLO latency, phone sync), this file points to them.

**Tags:** [F] = I read it on a fetched page or PDF. [S] = search-result summary only. [SELF] = a company or author's own claim, not independently checked. [ARITH] = my own arithmetic from tagged figures. [INF] = my inference or judgement, with no source.

**Method limits, read first:**
- The web-search budget for the session ran out after 5 searches in this pass. Everything after that came from direct fetches of URLs I already knew or found on fetched pages.
- Several topics therefore got **no** dedicated search: new 2025-2026 phone apps that call violations, academic papers on detecting last touch / out of bounds, pose-based foul and contact papers, and Indian participation numbers. These are listed under Open gaps. "Not found" here means "not found in this limited pass", not "does not exist".
- Fetches that failed: the FIBA OBR 2024 main rulebook PDF (404), the FIBA 3x3 full rules PDF (403), the Second Spectrum pages (404), the Hawk-Eye basketball page (404), the ShotTracker site (403) and Kaggle (no content).
- Rule text comes from: the FIBA **Official Interpretations 2024 (OBRI v1.0a, valid 1 Oct 2024)** PDF [F]; a **Basketball Ireland copy of the FIBA 3x3 rules** [F] (undated; it may be older than the FIBA 3x3 rules update of 20 Feb 2024 [S]); and Wikipedia [F].

---

## 1. Summary

1. **FIBA's own replay rules show which basketball calls are "objective".** In FIBA's Instant Replay System (IRS), review can always be used for 2-vs-3 points and shot-release timing, and only in the last 2:00 for goaltending/interference and for who caused out-of-bounds. **Travelling cannot be challenged "regardless of whether called or not"** (OBRI F-4.4) [F]. Shooting-foul status cannot be reviewed (F-3.3.1) [F]. FIBA also forbids using a team's own video for review (F-1.2) [F]. That is a useful framing: DSS is a players' agreement tool, not an official one.
2. **The NBA calls the same calls "black and white": out-of-bounds, goaltending and basket interference.**
   - Its goaltending tool works like this: a human picks the touch frame, then tracking data gives the ball state. It was used for "just over 80 reviews last year" [F, Defector].
   - Out-of-bounds review takes about 40 s on average. The NBA's target is about 0.5 s [F, Defector].
   - Optical tracking alone has gaps in detecting individual touches, so the NBA is testing a sensor "connected ball". It plans G-League use in 2026-27 and possible NBA use in 2027 or 2028 [F, Defector].
   - The takeaway [INF]: if arena multi-camera tracking cannot reliably decide last touch, a few phones will not either.
3. **Street-specific advantage [INF].** On a court with faded or missing lines, DSS can **define** the arc and sidelines virtually, through homography from taps, and both teams agree to it before the game. "Was the foot on the line" then becomes "was the foot on the agreed virtual line". This is more consistent than guessing at chalk marks.
4. **What is realistic on phones [INF from evidence]:**
   - Green: make/miss, scoreboard, game clock, a 12/24/14 s shot clock with a human or semi-automatic reset, and the 3x3 "clear the ball" check.
   - Amber: 2 vs 3 points, ball crossing a virtual sideline, 3-second count, possession change.
   - Red: last touch, travelling/gather, carry, goaltending, fouls.
5. **Hobby travel detectors are naive.** The ayushpai repo flags travel at `step_count >= 2` with no dribble, using 5-pixel ankle-y thresholds [F, source code]. That would flag a legal two-step layup under FIBA and NBA two-step rules [INF from F]. No travel or gather dataset or validated accuracy figure was found (consistent with 02).
6. **New datasets relevant to street 3x3:**
   - **TrackID3x3** (MMSports 2025) includes an outdoor 3x3 subset filmed on an **iPhone 13** (12 videos, 143,276 frames, 4K). Tracking+ID TI-HOTA is 85.53% indoor vs **71.03% outdoor** [F]. That gap is evidence that outdoor conditions hurt.
   - Others: SportsMOT (basketball, volleyball, football; 240 sequences) [F], SpaceJam (about 32,560 action examples) [F], and the DeepSportradar challenges [F].
7. **India.** Basketball is organised but fragmented.
   - BFI was founded in 1950 [F]. FIBA licenses 3BL as the professional 3x3 league for the subcontinent (since 2017; 18 teams) [F]. INBL (2021) ran into legal disputes [F]. BFI says an "India Basketball League" launches in 2026 [F].
   - India men's 3x3 finished 6th at the 2025 FIBA 3x3 Asia Cup and 12th in 2026 [F].
   - **No credible participation or court-count figures were found.**
8. **Basketball vs volleyball vs cricket for phones [INF].**
   - Basketball has the biggest, slowest ball: size 7 is 750–770 mm in circumference, about 24 cm across [F/ARITH]. That makes it the easiest ball to detect.
   - But basketball has the worst body occlusion and the fewest calls you can check objectively.
   - Volleyball has the cleanest objective call (ball in/out on a line) and phone precedent (eyes3, FairPlay; see 02).
   - Cricket has the smallest and fastest ball (224–229 mm circumference; over 138 km/h for fast bowlers) [F], but very clear line calls (crease).

---

## 2. Per-call sections

### 2.1 Made/missed shot, and 2 vs 3 points

**Rules**
- **FIBA full court:**
  - The 3-point line is 6.75 m on the arc and 6.60 m in the corners. The court is 28 x 15 m [F, Wikipedia].
  - Under IRS, "whether A1's successful goal shall count for 2 or 3 points" can be reviewed at any time of the game (OBRI F-3.3.2) [F]. Review must happen before the ball is live again after the next stoppage (F-3.3.4) [F].
  - The rule that the line belongs to the 2-point area was not fetched in rule text. It is the standard FIBA wording [INF, verify in OBR Art. 2/Art. 16].
- **FIBA 3x3:**
  - A shot from inside the arc is worth 1 point and a shot from behind it 2 points. A free throw is 1 point (Art. 5) [F, BI copy].
  - The court is 15 m x 11 m, with the "two point line (6.75m)" [F, BI copy].
  - **"At grassroots level, 3x3 can be played anywhere; court markings – if any are used – shall be adapted to the available space"** [F, BI copy]. This directly supports a virtual, agreed arc.
  - Under protest procedure, video may be used only to decide whether the last shot was released in time and/or whether it counts for 1 or 2 points (Art. 12.3) [F, BI copy].

**Professional tech**
- The NBA has a "3D mesh" that combines all tracking cameras into a 3D model of the shooter's foot and the floor. It is used as an extra replay angle, and "nearly every corner three is reviewed this way" [F, Defector]. Additional high-frame-rate feeds were expected "within weeks" [F, Defector].
- Hawk-Eye has done 3D optical tracking for the NBA since 2023-24 [F, NBA PR].
- SportVU, the earlier system, sampled at 25 Hz [F, Wikipedia].

**From video / phones**
- Make/miss:
  - avishah3/AI-Basketball-Shot-Detection-Tracker uses YOLOv8 for ball and hoop, plus a linear-regression trajectory. A shot counts as made if the projected path intersects the hoop. It claims 95% score detection and 97% shot detection, with no test protocol [SELF, F]. It was tested on outdoor phone video shot from the ground. It fails with multiple balls or hoops in frame [F]. Note for street courts [INF]: adjacent pickup games often share a court.
  - Earlier work: anishcd Faster R-CNN, Roboflow "made-basket" class (see 03).
  - Shipping apps that do make/miss: HomeCourt, ShotAI, SportsVisio (see 02). SportsVisio says it now covers basketball including 3x3 and volleyball, via upload, and needs the full court in frame [F]. Its site does not mention 2/3-point attribution or violations [F]. (02 cited an App Store review saying it does 2s/3s.)
- 2 vs 3 points:
  - The Roboflow 3-second tutorial shows the building blocks: court-keypoint YOLO model, homography to a canonical court, ankle keypoints from YOLOv11-pose [F]. Swap the paint polygon for the arc polygon and the same pipeline gives an "ankles at take-off vs arc" test [INF].
  - Its own stated weakness: bounding-box bottoms fail "when one foot is in and one is out" [F].

**Street-specific hard parts [INF unless tagged]**
- **Faded or missing arc.**
  - Calibrate once: tap four or more known points (baseline corners, free-throw line ends, or a cone layout when nothing is painted). Then draw a virtual 6.75 m arc from the rim.
  - If there are no lines at all, the rim position plus a measured baseline can anchor the court. This needs a tape measure or known court dimensions.
  - The 3x3 rule text explicitly allows adapted markings [F].
- **Foot at release.** The decision frame is the last ground contact before the jump. At 30 fps that is a 33 ms window [ARITH]. Feet are about 10 px wide on a 1080p phone filming half a court from the sideline [INF, unmeasured]. Expect "UNSURE" near the line. The NBA still uses human review even with arena 3D [F].
- **No net, or a chain net.**
  - No net removes the "net moved" cue that human scorers use, but it also removes net occlusion of the ball [INF].
  - A metal chain net is more opaque than nylon [INF].
  - A bent or tilted rim breaks the assumption that the rim is a circle seen as an ellipse. The user tap must define the rim ellipse; a detector alone is not enough [INF].
  - The rim can be missing entirely (backboard only). Then a "make" cannot be defined; the app must refuse.
  - **No study or dataset of net-less rims was found.**
- **Through-the-rim from below / ball passing in front of the rim.** One side-on camera cannot tell "through" from "in front" (depth ambiguity; see 03 S18). Mitigation: put a phone behind or under the backboard angle, or use a second phone at roughly 90 degrees [INF].

### 2.2 Out of bounds and last touch

**Rules (FIBA)**
- The ball is out of bounds when it touches a player or any other person who is out of bounds. The team whose player last touched the ball before it went out caused it. Example 23-4: the ball touching the knee of a seated substitute is out, and A1, who touched it last, caused it [F, OBRI].
- IRS can identify "the player who caused the ball to go out-of-bounds" **only when the game clock shows 2:00 or less in the fourth quarter** or overtime (F-3.2.20/21) [F].
- IRS **cannot** be used to decide whether a non-shooting player was out of bounds (F-3.2.22) [F].
- That lines are out of bounds and boundary lines are not part of the court is standard OBR Art. 2/23 wording. I did not fetch the rule text [INF].
- **3x3:** after any dead ball, including the ball leaving the court, play restarts with a check-ball exchange behind the arc at the top (Art. 8.3) [F]. The team that did not cause it gets the ball.

**Professional tech**
- The NBA lists sideline and baseline out-of-bounds as a camera-assisted call [F, AP/NBC].
- Out-of-bounds review takes about 40 s on average, and the target latency is about half a second [F, Defector].
- The NBA is testing a sensor-equipped "connected ball" because optical tracking has gaps on individual touches, "which matters for out-of-bounds calls". In a blind test of more than 100 players, no one could tell the ball was different [F, Defector]. A summer-league ball sensor weighed "about as much as a raisin", about 1 g [F, AP].
- The fact that the NBA needs a sensor in the ball is strong evidence that last touch is the hardest call [INF].

**From video / phones**
- **Not found:** any paper, dataset or product that decides last touch or out of bounds for basketball from phone video. (Not searched specifically; the budget was exhausted.)
- Line-call precedents exist in racquet sports and volleyball (see 02: SwingVision, eyes3, Line Umpire, FairPlay). Those are ball-bounce-vs-line calls, not touch attribution.

**Street hard parts [INF]**
- Sidelines are often a wall, fence, grass edge or drain. DSS should let players draw a **virtual sideline polygon** on the homography. "Out" then means ball ground contact or player foot outside the polygon.
- For a ball crossing the line, ground contact is detectable as a bounce (the vertical velocity sign change, as in the hobby dribble detector) when the bounce is in view. A ball flying out without bouncing hits a fence or wall; a 2D crossing is then ambiguous in depth unless the camera looks along the line.
- Last touch needs ball-hand contact attribution among 2 or more clustered players. This is the same occlusion problem that forced the NBA to use a sensor ball. Recommendation: offer **slow-mo replay plus a players' vote**, not an auto-call.

### 2.3 Travelling, gather, pivot foot, double dribble, carry/palming

**Rules (FIBA)**
- OBRI 25-4: a player "may not touch the court consecutively with the same foot or both feet after ending a dribble or gaining control of the ball" [F].
- OBRI 25-5: jumping off the left foot, landing on the left foot, then the right foot is travelling [F].
- Falling or sliding with the ball is legal. Rolling or standing up while holding it is travelling (25-1 to 25-3) [F].
- FIBA's rule judges steps after control is gained, so the first step is when a foot touches the floor after gaining control. This is the "zero step" or gather concept [S, FIBA referee presentation snippet].
- FIBA: "The moment one foot is lifted, the other foot becomes the pivot foot" [F, Wikipedia quoting OBR 2018].
- NBA and FIBA allow two steps after receiving the ball while moving or ending a dribble. NCAA and NFHS do not [F, Wikipedia].
- **FIBA explicitly bars challenges on travelling** (OBRI F-4.4) [F]. Travelling is also not in the IRS list.
- Double dribble (Art. 24): throwing the ball against a backboard is not a dribble (24-1) [F]. The rest of Art. 24 was not extracted.
- Carry/palming: no rule text fetched.
- **3x3:** the full-court OBR applies for situations not covered (header of the BI rules) [F].

**Professional tech**
- **Not found:** any league, NBA or FIBA, that automates travel, double dribble or carry. The NBA's automation list is out-of-bounds, goaltending and basket interference only [F].

**Papers / open source / accuracy**
- **ayushpai/AI-Basketball-Referee** source code, read directly [F]:
  - Travel: ball confidence 0.65, pose confidence 0.5. A dribble is when the ball centre-y change is above 18 px down and then above 18 px up. A step is when either ankle's y change is above 5 px, with a 7-frame cooldown. Travel = `ball_detected and step_count >= 2 and dribble_count == 0`. The step count resets after 20 frames without the ball.
  - Double dribble: "holding" = ball centre within 300 px of a wrist for more than 0.85 s, then any new dribble.
  - There is no gather logic, no pivot-foot identity, no team or player ID and no metrics. The thresholds are in raw pixels, so they depend on camera distance [INF].
  - Under the two-step rule, `>= 2` steps would flag legal moves [INF].
- **UGM thesis (Mediapipe-YOLO-LSTM)** and **IRJET 2024**: no violation-level accuracy found (see 02). Not re-fetched.
- **Datasets:**
  - SpaceJam: about 32,560 examples, as 16-frame RGB single-player clips plus joint-coordinate `.npy` files, MIT licence (sidebar). Classes are not listed in text; no accuracy is reported [F]. It may help a "dribble vs hold vs walk/run" state classifier; that is my inference, not a stated use.
  - **Not found:** any labelled dataset of travel, gather, pivot or carry events.

**Street hard parts [INF]**
- Pickup norms differ: "streetball" tolerance for carries and gathers. A strict FIBA engine would anger players. Make it an **opt-in "strict mode"**, or replay-only.
- Pivot foot identity needs per-foot ground contact. 2D ankle-y with a fixed pixel threshold confuses jumps, camera shake and the player moving toward or away from the camera.
- Telling a gather apart from a dribble needs the ball-hand relation at high frame rate. 30 fps is too coarse for a quick gather [INF].

### 2.4 Shot clock, game clock, 3 seconds, backcourt, goaltending, 3x3 "clear the ball"

**Shot clock and game clock**
- FIBA: 24 s. If the ball touches the ring and the **same** team regains control, the shot clock goes to **14 s** (OBRI 29/50-35) [F].
- Many throw-in cases in the frontcourt reset to 14 s (multiple OBRI examples) [F].
- If there is less than 24 s on the game clock when a new control starts, the shot clock is switched off (29/50-52) [F].
- **3x3:** a 12 s shot clock, which starts "as soon as the ball is in the offensive players' hands" (Art. 9.2) [F].
  - If there is no shot-clock device, the referee warns by counting the last 5 s [F].
  - Game: 10 minutes, or first to 21. Without a clock, FIBA recommends a score limit matched to the duration (10 min/10 pts; 15/15; 21/21) [F].
  - Overtime: first team to 2 points wins (Art. 6.3) [F].
- Pro tech: **not found** in this pass: automated shot-clock reset systems (ShotTracker and Genius not fetched).
- Phone [INF]:
  - A display-only clock with a big tap target is **green**.
  - Auto-reset on "ball touched ring" is amber. It needs rim-contact detection, which is a by-product of the make/miss tracker.
  - Auto-reset on possession change is amber/red, because it needs team classification.

**3 seconds**
- Rule: a player shall not stay in the opponents' restricted area for more than 3 consecutive seconds while their team controls a live ball in the frontcourt and the game clock runs (OBRI 26-3) [F].
- Leaving the court at the endline and re-entering does not reset the count (26-1) [F]. Releasing a shot ends control (26-4) [F].
- Whether 3x3 applies a 3-second rule is not stated in the BI copy. The OBR fallback clause would apply it; **not verified**.
- The Roboflow tutorial (22 Jul 2025, Bodner and Skalski) [F] uses YOLOv11 detection, SAM2 tracking, YOLOv11-pose ankles, court-keypoint homography and an FPS-based timer.
  - Inside = one ankle in the paint. Reset when both ankles are out.
  - Explicitly **no team classification and no offence/defence distinction**. No accuracy reported.
  - Licence note: YOLO11 is AGPL-3.0, RF-DETR is Apache 2.0 [F].
- Phone: **amber**. It needs team colour clustering, and street teams are often in mixed shirts ("shirts vs skins" or none).

**Backcourt / 8 seconds**
- Rules exist (OBR Art. 28/30; OBRI TOC lists "8 seconds" p. 53) [F, heading only].
- They are irrelevant to half-court and 3x3 pickup [INF].
- For full-court street games: a centre-line test on the homography is amber; team possession is the hard part.

**Goaltending / basket interference**
- FIBA IRS can check whether goaltending or interference was called correctly, but **only in the last 2:00** of the fourth quarter or overtime (F-3.2.7) [F].
- A head-coach challenge applies only when the referees **called** it (F-4.x) [F].
- Pro tech: in the NBA tool, a human picks the touch frame, then tracking data decides whether the ball was on its downward flight or above the rim [F, Defector]. The NBA is aiming for in-arena alerts at about 0.5 s [F].
- Phone: **red**. It needs 3D ball height relative to the rim and the apex of the flight, at touch time, from 1–3 phones. 03 found no phone 3D ball accuracy evidence.
- Street note [INF]: many pickup games simply don't call goaltending.

**3x3 "clear the ball"**
- Rule: after a defensive rebound or steal, the ball must be returned behind the arc by passing or dribbling (Art. 8.2) [F].
- After a made basket, the non-scoring team restarts from directly under the basket to a player behind the arc. The defence may not play for the ball in the no-charge semicircle (Art. 8.1) [F].
- **A player is "behind the arc" when neither foot is inside nor steps on the arc (Art. 8.4)** [F].
- The offensive team, after its own rebound, need not clear (Art. 8.2) [F].
- Phone: **amber-green [INF]**. With a virtual arc, the check is "after a possession change, did the ball handler have both feet outside the arc polygon (or pass to someone who did) before shooting?"
  - The hard part is detecting the possession change: telling a defensive rebound from an offensive one needs team ID.
  - This is the **most valuable street-3x3 call**, because "you didn't take it back" is a classic pickup argument [INF; no survey found].

### 2.5 Fouls and contact

**Rules**
- **Not extracted** from the rule text in this pass. The standard FIBA concepts are the cylinder principle and legal guarding position [INF, verify OBR Art. 33].
- FIBA IRS cannot be used to decide whether a foul was a shooting foul (F-3.3.1) [F]. Unsportsmanlike-foul status can be reviewed (F-2.7 context) [F].
- 3x3 penalties: team in penalty after 6 fouls. Fouls 7–9 give 2 free throws. 10+ give 2 free throws plus possession. A shooting foul inside the arc gives 1 free throw, behind it 2 (Art. 7) [F].

**Pro tech**
- The NBA and the referees' union frame automation around "black and white" calls only. The Defector piece "doesn't discuss fouls" [F].
- FIBA and Genius Sports list "automated officiating" in their 2035 partnership but name no foul tool (see 02).

**Research**
- **Not found** in this pass (search budget): pose-based contact detection papers for basketball.
- 02 lists an unverified 2024 IJCIS machine-vision foul-classification paper (403) and Lin et al. 2021 (not read).
- The NFL/Kaggle "1st and Future – Player Contact Detection" competition exists (title confirmed [F]), but its metric and results were not readable.

**Why fouls are subjective [INF, based on FIBA's own exclusions above]**
- A foul is not "contact". It is **illegal** contact that affects the play: who held position first, cylinder verticality, advantage gained, intent (for unsportsmanlike).
- Even with arena IRS, FIBA does not allow review of shooting-foul status.
- From phones, contact between overlapping 2D silhouettes cannot be told apart from depth overlap without multiple views.
- Recommendation: **red** for calls. Green for "foul claimed → slow-mo replay → team vote" plus foul counters (3x3 penalty logic is easy bookkeeping).

### 2.6 Ball and player tracking: datasets, models, phones

| Resource | What | Size / numbers | Tag |
|---|---|---|---|
| TrackID3x3 (Yamada et al., MMSports '25, arXiv 2503.18282) | 3x3 multi-player tracking + ID + pose; indoor (consumer cam), **outdoor (iPhone 13)**, drone | Indoor 42 videos / 7,531 frames / 720p; Outdoor 12 / 143,276 / 4K; Drone 6 (92 min) / 127,119 / 4K; total 277,926 frames. TI-HOTA indoor 85.53%, outdoor 71.03%. Drone HOTA ByteTrack 42.92%, BoT-SORT 49.98%. Pose PDJ outdoor up to 89.43% (RTMPose) | [F] |
| TrackID3x3 code/data | github.com/open-starlab/TrackID3x3 | Paper says "will be available"; not verified | [F] |
| SportsMOT (Cui et al. 2023, arXiv 2304.05170) | MOT in basketball, volleyball, football | 240 sequences, >150K frames, >1.6M boxes; "key challenge ... object association" | [F] |
| DeepSportradar challenges | Basketball instance segmentation (occlusion focus), camera calibration, **ball 3D localisation**, player re-ID | Prize pools $1,000 each; sizes not on the org page | [F] |
| SpaceJam | Basketball action recognition | ~32,560 examples; 16-frame clips + 2D joints | [F] |
| Related works cited by TrackID3x3 | Basketball-SORT (Hu et al. 2024), pose virtual markers for 3x3 (Yin et al. 2024), 3DSP basketball pose (Yeung et al. 2024), DeepSportLab (2021), APIDIS / SPIROUDOME | Not read | [F, names only] |
| Roboflow basketball models | player-detection-2 (model 8), court-detection-2 keypoints (model 13) on Universe | Metrics not reported | [F] |

- **Multi-camera 3D basketball:**
  - Pro: the Hawk-Eye NBA system ("3D optical tracking ... sub-second latency") [F] and the NBA 3D mesh [F].
  - Research: the DeepSportradar ball-3D-localisation challenge [F]. TrackID3x3 cites no multi-camera 3D basketball work [F].
  - **Not found:** any phone-based multi-camera basketball 3D system.
- **Occlusion:**
  - TrackID3x3 reports ID switches during occlusion and failed keypoints for occluded players [F].
  - SportsMOT says association, not detection, is the bottleneck [F].
  - DeepSportradar ran a segmentation challenge specifically about occlusion [F].
- **Phone apps (beyond 02):**
  - SportsVisio now lists basketball (including 3x3) and volleyball, upload-based, with a free trial of 2 games, and a "Coach Mode 26" release on 5 Oct 2026 [F]. No violation calls are mentioned [F].
  - HomeCourt's site shows copyright 2017–2022 and no violation features [F].
  - **New 2025–2026 entrants that call violations: not found** (not searched, budget).

### 2.7 (India is section 4)

---

## 3. Feasibility table

Colours are my judgement [INF], based on the evidence cited. Assumed setup: 2–4 Android phones on tripods, 30–60 fps live and 120/240 fps where supported, offline.

| Call | Pro tech | Phone feasibility | Evidence |
|---|---|---|---|
| Make / miss | Noah, ShotTracker, Hawk-Eye tracking | **Green** | Shipping apps (02); avishah3 95% [SELF]; rim tap fixes bent rims; refuse if no rim |
| 2 vs 3 (1 vs 2 in 3x3) | NBA 3D mesh + human review, still reviews nearly every corner three [F]; FIBA IRS any time [F] | **Amber** | Homography + ankle pose (Roboflow pattern) [F]; one-in/one-out foot failure noted [F]; 3x3 allows adapted markings [F] |
| Virtual arc / sideline | n/a (painted lines) | **Green** for drawing; accuracy depends on tripod stability | Standard homography [INF]; no published test (03) |
| Ball out of bounds (bounce outside line) | NBA camera-assisted; 40 s human review avg [F] | **Amber** | Bounce detection is simple [F code]; depth ambiguity off-axis [INF] |
| Player stepped out | IRS cannot review non-shooter OOB [F] | **Amber/Red** | Foot-on-line at sideline, often occluded |
| Last touch | NBA testing sensor ball because optical misses touches [F] | **Red** → replay + vote | No phone/video method found |
| Travelling / gather / pivot | None automated; FIBA bars challenge [F] | **Red** → replay only | Hobby code naive [F]; no dataset |
| Double dribble | None | **Amber/Red** | Hobby code: 300 px / 0.85 s hold [F]; no accuracy |
| Carry / palming | None | **Red** | Nothing found |
| Game clock / scoreboard | Standard | **Green** | Display logic |
| Shot clock 24/14, 3x3 12 s | Human operator | **Green** (manual/tap) / **Amber** (auto reset on rim touch) | OBRI 29/50-35 [F]; 3x3 Art 9.2 [F] |
| 3 seconds | None automated found | **Amber** | Roboflow demo, no team ID, no accuracy [F] |
| Backcourt / 8 s | Human | **Amber** (full court only); N/A for half-court | Rule headings [F] |
| Goaltending / interference | NBA: human frame + tracking [F]; IRS last 2:00 only [F] | **Red** | Needs 3D ball vs rim height |
| 3x3 clear-the-ball | Human | **Amber/Green** | Art 8.2/8.4 "neither foot ... on the arc" [F] |
| Fouls / contact | Not automated anywhere found; IRS can't review shooting-foul status [F] | **Red** → foul counter + replay + vote | Subjective by rule design |
| Shot release before buzzer | FIBA IRS any time; 3x3 protest video allowed [F] | **Green/Amber** | Clock frame plus ball-leaves-hand frame; needs synced clock |

---

## 4. India

**Fetched facts**
- **BFI:** founded 1950, FIBA member since 1936, first national championship 1934 [F, Wikipedia].
- **Governance:** BFI has had disputes with CPBL (May 2024 court restraint headline) and INBL (June 2024) [F, Wikipedia]. BFI describes an "India Basketball League" (5x5 and 3x3) launching in 2026 [F].
- **Other competitions:** Indian School Basketball League and Indian College Basketball League are listed, with no figures [F].
- **3BL:**
  - FIBA-granted exclusive right to run a pro 3x3 league for India, Sri Lanka, Bangladesh, Nepal, Maldives and Bhutan.
  - Founded 2017 (YKBK Enterprise, Gurugram). 18 teams (12 men's, 6 women's) across many cities, including Aizawl, Ludhiana, Kochi and Coimbatore. Broadcast on SonySix and SonyLIV [F].
  - No participation or prize figures were found [F].
- **INBL:**
  - Founded 2021 and licensed by BFI for five years to run the competition "and promote 3x3" [F].
  - 2022–23 season in Kochi, Pune and Delhi; the 2024 pro relaunch did not happen because of legal disputes [F].
  - 2025 InBL Pro (U25): Gujarat Stallions won [F].
- **UBA:** launched 2015, four seasons, folded around 2017 [F].
- **National teams:** India men's 3x3 at the FIBA 3x3 Asia Cup finished 9th (2022), 11th (2023), 6th (2025) and 12th (2026). At the 2022 Asian Games they were 10th [F]. India women's 3x3 won the 2013 Asian Championship [F, BFI page].
- **NBA footprint:**
  - NBA refurbished a Mumbai court (2009) [F].
  - IMG-Reliance signed a 30-year deal with BFI (2010) [F].
  - NBA Basketball Schools has 12+ centres (2017) [F].
  - NBA preseason games were played in Mumbai, 4–5 Oct 2019, tied to the Reliance Foundation Jr. NBA programme [F].
  - Jr. NBA reach figures: **not found** (Wikipedia page 404; not searched).
- **Community pockets:** strong among Tibetans in Dharamshala; institutional teams (Railways, ONGC, banks, KSEB) [F].
- **FIBA on 3x3 globally:** "the number one urban team sport in the world". Playable "anywhere by anybody" with a hoop, a half court and six players, including "on the streets" [F, FIBA; SELF claim, no numbers on the page].

**Not found** in this pass (all need a dedicated search):
- The number of basketball players in India.
- The number of outdoor or public courts.
- Khelo India basketball figures.
- Jr. NBA India reach.
- Registered FIBA 3x3 (play.fiba3x3.com) players and events in India.
- Any description or survey of how Indian pickup games are run (scoring to 11/21, "make it take it", call-your-own-fouls norms).

Do not put any participation number in a pitch until these are sourced.

**What local games look like [INF, not sourced]**
- Half-court 3v3 or 4v4 on school, college, municipal or apartment courts. Self-called fouls, no clocks.
- College fests and corporate 3x3 tournaments with one volunteer referee.
- The BI rule note "if a game clock is not available the running time's length is at the organizer's discretion" [F] matches that reality.
- Validate this with on-ground interviews before pitching.

---

## 5. Basketball vs volleyball vs cricket for a phone build

| Factor | Basketball | Volleyball | Cricket |
|---|---|---|---|
| Ball size | Size 7: 750–770 mm circumference, 580–620 g; size 6 (3x3): 715–730 mm [F]; about 23–24.5 cm diameter [ARITH] | 65–67 cm circumference, 260–280 g [F]; about 21 cm diameter [ARITH] | 224–229 mm circumference, 156–163 g [F]; about 7.2 cm diameter [ARITH]. Gully cricket uses tennis balls (architecture doc) |
| Ball speed | Not found (shots and passes are slower than spikes; no source) | Spike/serve speed not on the fetched page | Fast bowlers above 138 km/h; record 161.3 km/h [F] |
| Occlusion | Severe: 6–10 bodies around the ball and rim; TrackID3x3 notes ID switches in occlusion [F] | Moderate: net separates teams; line calls happen at the court edge | Low for crease calls; the keeper and batter can occlude stumping (03) |
| Objectively checkable calls | Make/miss, 2/3 points, clocks, ball out (bounce), clear-the-ball. Last touch, travel, carry, goaltending and fouls are judgement calls or need 3D | In/out on lines (strong phone precedent: eyes3, FairPlay, see 02); touches and net faults are harder | No-ball (front foot), run-out, stumping, wides (line-referenced). LBW needs 3D prediction (03: red) |
| Pro precedent for automation | NBA automates only OOB, goaltending, interference, and still via human-in-loop [F] | Hawk-Eye-style challenge systems exist (not fetched this pass) | ICC TV-umpire no-ball (03) |
| Phone precedent | Make/miss apps only; no violation app found | Phone line-calling apps exist (02) | Hobby/academic no-ball work (03) |

**Verdict [INF]**
- Basketball is the **easiest to track** (large ball, slow, 3x3 fits one half court) but the **hardest to officiate**: most disputed street calls (last touch, travel, fouls) are the ones that are not objectively checkable.
- So a basketball DSS should sell the **broadcast layer**: scoreboard, clocks, voice calls for makes, slow-mo replay for disputes, stats, and an agreed virtual arc. The "referee" claims should stay limited to scoring, clocks and clear-the-ball.
- Volleyball has the cleanest single objective call (ball in/out) with existing phone competitors.
- Cricket has the strongest "DRS" brand fit and line-referenced calls, but the smallest and fastest ball (see 01 and 03).

---

## 6. Open gaps (need follow-up searches)

1. New 2025–2026 phone or consumer products that claim violation calls in basketball (none checked this pass).
2. Papers on last touch / out-of-bounds detection from video; pose-based contact or foul detection with accuracy numbers.
3. Current FIBA 3x3 rules (20 Feb 2024 full version), to confirm Art. 8 wording, 3-second applicability and stalling text. The BI copy is undated.
4. Full OBR 2024 text: Art. 2 (lines), Art. 24 (double dribble wording), Art. 25 (gather and step wording), Art. 31 (goaltending), Art. 33 (contact).
5. Automated shot-clock reset products (ShotTracker, Genius, Sportradar) and how they detect a rim touch.
6. Hawk-Eye NBA camera count and skeletal-point count (the PR does not state them) [F].
7. India: player counts, court counts, Jr. NBA reach, 3x3 event volume, pickup-norm surveys.
8. Typical basketball shot and pass speeds and volleyball spike speeds from a citable source.
9. Behaviour of net-less or chain-net rims in rim/ball detectors: no data at all.
10. Accuracy of homography from user taps on worn outdoor courts: no published test (also flagged in 03).

---

## 7. Sources

**Rules**
- FIBA Official Basketball Rules Interpretations 2024 (OBRI v1.0a, valid 1 Oct 2024) [F]: https://assets.fiba.basketball/image/upload/documents-corporate-fiba-official-rules-2024-obri-v10a.pdf
- FIBA OBR 2024 v1.0 [404 on fetch]: https://assets.fiba.basketball/image/upload/documents-corporate-fiba-official-rules-2024-v10.pdf
- FIBA 3x3 rules, Basketball Ireland copy [F]: https://ireland.basketball/uploads/ed/BI3x3Rules.pdf
- FIBA 3x3 full rules [403]: https://fiba3x3.com/docs/fiba-3x3-basketball-rules-full-version.pdf ; rules index (20/02/2024 date) [S]: https://www.fiba3x3.basketball/rules
- FIBA "Get to know the rules of 3x3" [F]: https://about.fiba.basketball/en/news/simple-fast-entertaining-get-to-know-the-rules-of-fiba-3x3-basketball
- FIBA 3x3 overview [F]: https://about.fiba.basketball/en/our-sport/3x3-basketball
- FIBA Article 25 referee presentation [S]: https://docs.google.com/presentation/d/1XraTMdNAsP1WkZXIqS4oMhWGucBU33zn/htmlpresent
- Wikipedia, Traveling (basketball) [F]: https://en.wikipedia.org/wiki/Traveling_(basketball)
- Wikipedia, Basketball court [F]: https://en.wikipedia.org/wiki/Basketball_court

**Pro tech**
- AP / NBC Chicago, "It's called automated officiating", 14 Oct 2025 [F]: https://www.nbcchicago.com/nba/nba-automated-officiating-tool-referees/3838326/
- Defector, "What referees really think about automated officiating coming to the NBA" [F]: https://defector.com/what-referees-really-think-about-automated-officiating-coming-to-the-nba
- NBA x Hawk-Eye partnership PR, 9 Mar 2023 [F]: https://pr.nba.com/nba-sony-hawk-eye-innovations-partnership
- Wikipedia, SportVU [F]: https://en.wikipedia.org/wiki/SportVU
- Failed: https://www.hawkeyeinnovations.com/sports/basketball (404), https://www.geniussports.com/second-spectrum/ (404), https://en.wikipedia.org/wiki/Second_Spectrum (404), https://www.shottracker.com/ (403)

**Research and open source**
- TrackID3x3, arXiv 2503.18282 [F]: https://arxiv.org/abs/2503.18282 , https://arxiv.org/html/2503.18282v2 ; code: https://github.com/open-starlab/TrackID3x3 (not verified)
- SportsMOT, arXiv 2304.05170 [F]: https://arxiv.org/abs/2304.05170
- DeepSportradar org [F]: https://github.com/DeepSportradar
- SpaceJam [F]: https://github.com/simonefrancia/SpaceJam
- Roboflow 3-second violation tutorial, 22 Jul 2025 [F]: https://roboflow.com/blog/detect-3-second-violation-ai-basketball
- avishah3 shot detection [F]: https://github.com/avishah3/AI-Basketball-Shot-Detection-Tracker
- ayushpai AI-Basketball-Referee [F]: https://github.com/ayushpai/AI-Basketball-Referee ; https://raw.githubusercontent.com/ayushpai/AI-Basketball-Referee/main/travel_detection.py ; https://raw.githubusercontent.com/ayushpai/AI-Basketball-Referee/main/double_dribble.py
- Kaggle NFL Player Contact Detection (title only) [F]: https://www.kaggle.com/competitions/nfl-player-contact-detection

**Apps**
- SportsVisio [F]: https://sportsvisio.com/
- HomeCourt [F]: https://www.homecourt.ai/

**India**
- Wikipedia, Basketball in India [F]: https://en.wikipedia.org/wiki/Basketball_in_India
- Wikipedia, Basketball Federation of India [F]: https://en.wikipedia.org/wiki/Basketball_Federation_of_India
- Wikipedia, 3BL [F]: https://en.wikipedia.org/wiki/3BL
- Wikipedia, Indian National Basketball League [F]: https://en.wikipedia.org/wiki/Indian_National_Basketball_League
- Wikipedia, India men's national 3x3 team [F]: https://en.wikipedia.org/wiki/India_men%27s_national_3x3_team

**Ball specs**
- Wikipedia, Basketball (ball) [F]: https://en.wikipedia.org/wiki/Basketball_(ball)
- Wikipedia, Volleyball (ball) [F]: https://en.wikipedia.org/wiki/Volleyball_(ball)
- Wikipedia, Cricket ball [F]: https://en.wikipedia.org/wiki/Cricket_ball
- Wikipedia, Fast bowling [F]: https://en.wikipedia.org/wiki/Fast_bowling
