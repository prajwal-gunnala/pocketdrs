# DSS ("DRS for Street Sports"): how each umpiring call is made, by the Laws, by pro tech and by phones

Compiled 2026-12-15. This file builds on `pocketdrs/research/00`, `01` and `03`, which already cover competitor products, YOLO/TrackNet/ByteTrack, CameraX high-speed capture, libsoftwaresync, front-foot no-ball papers, A-Eye run-out and Roboflow datasets. None of that is repeated here. It only fills gaps or corrects those files.

**Tags.** [F] = read on a fetched page or PDF. [S] = seen only in a search-result snippet or summary. [SELF] = claim made by the company itself. [CALC] = my own arithmetic from stated inputs (not a source figure).

**Limits on method.** The session's web-search quota ran out partway through. After that, only pages whose URLs I already had could be fetched. ESPNcricinfo, Semantic Scholar, TechRxiv, ResearchGate and some lords.org law pages blocked fetching (403/404), so some points stay [S]. The ECB DRS 2026 PDF was read in full [F] and is the main primary source for professional procedure.

---

## 1. Key findings

1. **Street cricket usually doesn't play LBW at all.** Two gully-cricket rule guides say LBW is "almost always removed" [F] or advise "not to have LBWs" [F]. The reason given is that no neutral umpire is available and LBW causes fights. Tennis-ball tournament rulebooks also say "LBW is not applicable" or "No LBW" [S]. This backs up the existing decision not to lead with LBW (00-validation-notes §Decisions 4). It also changes the pitch. The disputes that actually happen in street cricket are about catches (including one-tip-one-hand), "boundary out" or wall rules, wides, edges ("caught behind") and run-outs.
2. **Professional ball tracking won't rule on far-from-stumps LBWs either.** Under ECB DRS 2026 §3.4.6(d), a Not-out decision stands if first interception is **300 cm or more** from the stumps. It also stands if interception is **250 to 300 cm** away and pitching-to-interception is **under 40 cm** [F]. This is the current form of the old "2.5 m rule". It exists because the predicted path was thought to lose accuracy over longer distances [S]. A phone system predicting a tennis ball after a bounce on uneven ground has a weaker basis than Hawk-Eye. It would need wider uncertainty bands, not narrower ones.
3. **Hawk-Eye's published specs conflict across sources.** Reported camera counts are 6 [F, Wikipedia DRS], 6–7, up to 10, or 8 [S]. Frame rates are 340 fps [F, Wikipedia DRS], 120 fps (older ESPNcricinfo) [S] or 500 fps (Guinness) [S]. Accuracy is quoted as "2.6 mm" [F, Wikipedia citing ResearchGate] or "3.6 mm mean error" [F, Wikipedia citing the archived Hawk-Eye site; tennis]. The 3.6 mm figure is [SELF]. The 3.6 mm vs 67 mm comparison was for a tennis ball. No independent cricket LBW accuracy figure is published. The ICC used Computer Vision Consulting and MIT for tests in 2012–2015 [S/F], but I found no published results.
4. **An audio edge detector on a second phone already exists as a product.** UMP (dormant since 2021) recommends one device as "Control/Camera" and a partner device as "Audio Recorder" [S, App Store snippet]. The only academic bat-vs-pad audio classifier I found (Rock et al., 2013) got 97.5%, meaning 1 error in 40 test clips. It was trained on 260 clips from a broadcast-grade stump mic at 44.1 kHz [F]. That is a tiny, leather-ball dataset. I found no tennis-ball or phone-mic edge dataset.
5. **Phone placement matters for audio sync.** Sound takes about 58 ms to travel 20 m, which is about 7 frames at 120 fps [CALC, using speed of sound ≈ 343 m/s]. So the sound must come from the phone nearest the bat (the keeper's-end phone). Otherwise each phone's distance and audio pipeline latency must be modelled. Real-Time Snicko exists precisely to remove manual audio/video alignment [F, Wikipedia Snickometer].
6. **Clean vs grounded catches:** I found no paper or product that does this automatically. Even at pro level it is decided from a human replay. The ICC dropped the soft signal from 1 June 2023 partly because replays "may seem inconclusive" [S]. One umpire noted that replays turn a 3-D scene into 2-D [S]. MCC's 2026 Laws add "complete control" definitions (A2.7/A2.8) for catches and for ball-in-hand run-outs [F].
7. **The new MCC Laws took effect in October 2026** (first new edition since 2022, 73 meaningful changes) [F]. They change several things this project touches: boundary catching (the "bunny hop" is gone), overthrows, "finally settled", wicket-keeper position, hit wicket, and "held in hand"/"complete control" definitions. Any rules engine should target the 2026 code.
8. **Wides and waist-high no-balls are already measured by ball tracking in the IPL.** Hawk-Eye measures ball height at the popping crease. It compares that with each batter's toe-to-waist height (since 2024) or toe-to-head height (2025), both measured in advance and stored in a database [F]. For off-side wides, the guideline "will move with the batter" [F]. A 2026 review showed the ball at 1.03 m against a 1.03 m threshold, and the call was upheld as umpire's call [S]. This is a simple measurement a calibrated side-on phone could copy, so it is a stronger demo than LBW.
9. **Crick-net, the only waist-high no-ball CNN found, has been withdrawn** by its author (arXiv v2, Jan 2021) [F]. 03-technical-feasibility cites it as live evidence, so that should be corrected.
10. **Multi-camera ball handoff:** the methods exist in other sports. Kim et al. 2019 track a baseball across unsynchronized cameras and estimate the capture delay [S]. Tamaki & Saito handle a ball with unsynchronized cameras [S]. Patent US 12186643 uses one camera's trajectory to set a region of interest in the next camera [S]. EPFL and Maksai (CVPR 2016) use factor-graph or physics-constrained multi-view ball tracking [S]. **No cricket or tennis-ball dataset from phones at high frame rate exists** [S]. WASB (code public) covers 5 sports datasets; cricket is not mentioned [F].

---

## 2. Per-call sections

### 2.1 LBW

**Law.** The MCC Law 36 page would not fetch (404 and redirect). From the ICC/ECB playing conditions [F]:
- **Pitching:** the centre of the ball at pitching is judged against the Pitching Zone, the area between the outer edges of the stumps. If it pitched **Outside Leg**, the batter must be Not out.
- **Impact:** judged at **first interception** against a 3-D Impact Zone "extending between both wickets to an indefinite height". If the batter made no genuine attempt to play, impact outside off can still be out.
- **Wicket:** whether the ball "would have hit the wicket" is judged at the wicket plane.
- **Struck on the full:** the line before interception is projected forward as if it continued, "irrespective of whether the ball might have pitched subsequently" (Law 36.2.3 via ECB §3.4.7–3.4.8) [F]. Post-pitch height stays the bowler's end umpire's judgement [F, ICC App D].

**Umpire's call (ECB DRS 2026 / ICC Appendix D) [F]:**
- **Impact:** "In Line" if the centre of the ball is in the zone. "Umpire's Call" if part of the ball is in the zone but the centre is outside. "Outside" if no part is in.
- **Wicket:** "Hitting" if the centre of the ball is inside the Wicket Zone. "Umpire's Call" if the ball hits the wicket but its centre is outside the zone. Otherwise "Missing".
- **Wicket Zone:**
  - ECB 2026 defines it as the whole outline of the wicket from base to top of stumps, including the bails where they stick up.
  - The ICC Test page I fetched still says "bottom of the bails".
  - The ICC raised the height margin on 4 April 2021 [F, Wikipedia DRS]. Sources differ on whether the new limit is the "top of the stumps" or the "top of the bails" [S].
- **Distance limits [F]:** a Not-out decision stands if interception is **≥300 cm** from the stumps, or **250 to 300 cm** with pitching-to-interception **<40 cm**.
- **History [S]:** the old 2.5 m rule existed because "the predictive path … lost its accuracy" beyond that distance. The ICC tweaked its wording at the 2011 World Cup. The umpire's-call margin was widened in Oct 2012 and narrowed in July 2016 [F, Wikipedia DRS]. Since 2017 a team keeps its review when the result is umpire's call [F, Wikipedia DRS; ECB 2026 "Unchanged – Umpire's Call" doesn't count against the limit].

**How Hawk-Eye decides:**
- Triangulation from at least 2 cameras per frame; ball pixels are found in each view, and the 3-D track is built frame by frame [F, Wikipedia Hawk-Eye].
- Cameras and frame rate: 6 cameras at 340 fps per Wikipedia DRS [F]; Virtual Eye is 4 cameras at 230 fps [F]. Other sources say 120 fps [S] or 500 fps [S]. The numbers conflict.
- Accuracy: 2.6 mm [F, Wikipedia] or 3.6 mm mean error for tennis [F, Wikipedia; SELF].
- Collins & Evans (2008) argue that hiding the margin of error gives a "spurious depiction". They suggest that if the mean error is 3.6 mm, some errors could exceed 9 mm. Hawk-Eye disputes the normal-error assumption [S].
- Collins & Evans also suggest the gap between bounce and pad may be too short to capture the roughly 3 frames needed [F, Wikipedia summarising them].
- The ICC used Computer Vision Consulting Ltd (2012) and MIT to test pitching and stump-impact predictions, with an IR camera on the pitch as reference [S]. A 2015 MIT/Loughborough session tested edge detection with a swinging-arm rig and an instrumented bat [F]. **No accuracy results have been published** [F/S].

**Phone and few-camera systems:**
- Fulltrack, HowzApp and kafle1/drs are covered in 01-competitors.
- New here:
  - A TechRxiv/ResearchGate preprint, "3D Ball Trajectory from a Single Camera: A Cost-Effective Ball Estimation Technique for Cricket", reports Kalman smoothing cutting RMSE from 42.7 to 19.2 mm. The snippet says it was evaluated on DeepSport, which is a basketball dataset, and both pages blocked fetching [S]. Treat it as unverified and possibly not cricket data.
  - A 2009 Canterbury honours report used two webcams for stereo tracking of a cricket ball. It reported ">90%" tracking but concluded that "low-cost hardware is too much of a limitation" [S].
  - A 2020 hobby blog plans a two-camera stereo DRS behind the bowler's stumps but reports no results [F].
  - Patent GB2357207A covers two or more cameras and trajectory prediction "principally for lbw" [S].
  - Monocular 3-D work: "Where Is The Ball" (2025) uses an LSTM trained on synthetic data and reports no figures in the abstract [F]. A soccer single-camera paper says depth is ill-posed [S].
  - **I found no published LBW accuracy for any phone or two-camera system.**

**Ball physics: tennis or tape ball vs leather.**
- Tennis ball COR is about 0.75, and cricket balls are "a lot less bouncy" [S, Univ. Sydney physics page; fetch timed out]. A worked cricket-ball example on the same page gives COR 0.58 [S].
- ITF rebound spec: dropped from 254 cm, a tennis ball must rebound 135–147 cm (medium and slow types) or 138–151 cm (fast type) [S, ITF booklet snippet].
- Mondal et al. 2025 (IJHMSS 13(6)) tested soft tennis, hard tennis, synthetic and leather balls on turf, astroturf and concrete [S]:
  - Pitch type did not significantly change COR.
  - Tennis balls bounced higher.
  - Tennis balls did not differ from each other, and leather did not differ from synthetic.
- A Cambridge thesis on soil pitches found bounce height varied by up to 22.8% under repeated loading [S].
- Tape ball [F, Wikipedia; journalism only, no controlled studies]: heavier than a tennis ball, unpredictable bounce, more pace off the pitch, late swing that is "relatively easy", less turn, and loose tape changes behaviour. An estimate that it travels about 20% faster in the air is unsourced.
- Swing research covers leather balls only (2024 review in *Flow*) [S].
- **I found no measured study of tape-ball or tennis-ball swing, or of bounce on rough street surfaces.**

**Hard parts on a street:**
- Improvised stumps have no standard Wicket Zone.
- There are no crease lines, so the pitching zone has to be calibrated.
- Uneven tar or concrete plus a tape ball that changes as it wears means no reliable bounce model.
- Pitch length varies.
- Gully cricket usually excludes LBW anyway.

### 2.2 Edges and caught behind

**Law/procedure.** A sound-based edge detector is a minimum requirement for Player Reviews in ECB DRS 2026. UltraEdge (Hawk-Eye) is approved, and the ICC also lists Real-Time Snickometer (BBG) and Hot Spot (BBG) [F]. Stump-mic sound is played at normal speed and in slow motion [F].

**Pro tech:**
- **Snicko:** invented by Allan Plaskett in the mid-1990s and introduced on Channel 4 in 1999. It was not trusted for DRS at first. Real-Time Snicko arrived in the 2013–14 Ashes and removes manual sync. A sharp spike in line with the ball passing the bat means bat contact; pad or ground sounds give flatter waveforms; a human interprets the result [F].
- **Hot Spot:** infrared cameras (originally a CEDIP Emerald LR, later SLX-Hawk). Images were improved for 2012. Silicone tape can hide faint edges (MIT report) [F, Wikipedia DRS]. Cost was quoted at about $6,000 per day for 2 cameras [S, undated mirror]. Not feasible on a phone.

**Research:** Rock, Als, Gibbs & Hunte (UWI Barbados, *J. Systemics, Cybernetics & Informatics* 11(1), 2013) [F]:
- Setup: Shure SLX supercardioid mic behind the stumps, 16-bit PCM at 44.1 kHz.
- Features and model: CWT features (xcorr, pseudo-frequency, σ, kurtosis, skewness) fed to a 5-3-1 MLP.
- Data: trained on 260 clips (130 bat, 130 pad); tested on 40 clips. Result: 97.5% (1 error).
- An earlier wavelet study got 92% [S].
- I found no deep-learning or spectrogram edge paper from 2022–2025.

**Phone feasibility:**
- The keeper's-end phone is only a few metres from the bat and is the natural microphone. UMP already used a separate "Audio Recorder" device [S].
- Hard parts:
  - Tennis and tape balls make a different, softer sound. I found no data on this.
  - Street noise.
  - Telling bat-ground, bat-pad and glove sounds apart.
  - Phone audio latency and the speed of sound: 1 m ≈ 2.9 ms; 20 m ≈ 58 ms [CALC].
  - Gully cricket's common "no runs behind the wicket" rule [F] means edges are mainly about caught-behind.

### 2.3 Catches: clean vs grounded, and boundary catches

**Law:**
- Law 33: a catch is fair even if the hand holding the ball touches the ground (33.2.2.1).
- The catch runs from first contact until the fielder has "complete control over both the ball and his/her own movement" (33.3). The 2023 Starc–Duckett ruling said Not out because Starc was still sliding [S].
- 2026 Laws: "complete control" means the fielder could keep hold of the ball as long as they like (A2.8) [F].
- Boundary catches (Law 19.5.2, 2026): a fielder who leaves the field may touch the ball only once while airborne. After that they must be wholly inside the boundary for the rest of the delivery [F].

**Pro procedure:**
- A third-umpire replay. Since 1 June 2023 the ICC has used no soft signal [S]. ECB domestic 2026 still uses a soft signal, and an inconclusive replay keeps the on-field decision [F].
- For boundaries, an inconclusive replay means the default is **no boundary** [F].

**Research:** none found on automated grounded-catch detection [S]. There is one undescribed Roboflow "cricket catch" dataset (CC BY 4.0) [S].

**Gully rule:** "one tip one hand" means a one-handed catch after one bounce is out, and using the other hand is not allowed [F]. Variants allow a catch off a wall or roof [S]. So the question shifts from "did it touch the ground?" to "how many bounces, and how many hands?". Bounce counting from audio plus video may be easier than spotting a grounded catch, but nobody has studied it.

**Hard parts:** the ball is hidden in the hand at the decisive moment; 2-D foreshortening; deciding "control" involves judgement.

### 2.4 Boundary four vs six

**Law:** six only if the ball, struck by the bat, is first grounded beyond the boundary without touching the ground inside the field (2017 Law 19.7) [S]. A fielder counts as grounded beyond the boundary if touching the rope or the ground beyond it (Law 19.5) [S]. I could not fetch the 2026 wording of 19.7.

**Pro tech:** only third-umpire replays (ECB §2.3: four or six, fielder touching boundary, overthrows); inconclusive means no boundary [F]. **No ball-tracking or sensor boundary system found** [S]. Only patents (RF-tag ball, tennis line sensors) and a speculative LED-rope article [S].

**Gully variants:** "Boundary Out" means a ball hit over the boundary on the full is **out**. If it hits a tree or wall inside first, it scores four [F]. Hitting a neighbour's house, window or vehicle is out [F]. These all turn into the same question: did the ball touch the ground or a wall before the line? A boundary phone on a tripod looking along the line can answer that. This is the most feasible boundary use case.

### 2.5 Run-out and stumping (gaps only)

- **Moment the wicket is broken (ECB 2026 §4.1–4.2) [F]:** the first frame in which a bail has lost all contact with the top of the stumps and later frames show it permanently removed. With LED wickets, it is the first frame in which the LEDs light and later frames show the bail removed.
- **Zing timing:** the bail sensors "determine within 1/1000 of a second when the wicket is broken" (ICC, 7 Dec 2012) [F]. A radio signal lights the stumps [F].
- **Cheap "Zing backyard bails" exist** but are explicitly "not the high-tech system used in TV cricket" [S]. Club Zing claims to survive impacts at 160 km/h [S, sponsored].
- **2026 Laws:** for a run-out or stumping the ball must be "held" with complete control, not just touching the hand [F]. That adds a hand-ball possession check that vision would need to make.
- **Frame-rate need [CALC]:** at a running speed of v m/s, a frame gap at f fps equals v/f metres. For example, 6 m/s gives 20 cm per frame at 30 fps, 5 cm at 120 fps and 2.5 cm at 240 fps. The 6 m/s is an illustrative assumption; **I found no source for batter running speed.** I found no study on broadcast frame-rate error for run-outs.
- **Street-specific:** improvised stumps often have no bails, so the "wicket broken" event has to be redefined (for example, the ball touching the stumps or the stumps moving). There is no crease, so a virtual crease must be calibrated. A dismissed teammate acting as non-striker means run-outs at both ends are possible [F].

### 2.6 Wides and waist-high full-toss no-balls

- **Law and playing conditions [F, ICC ODI cl. 22]:** a ball is wide unless "sufficiently within reach" for a normal stroke, with a "very strict and consistent interpretation". The clause sets no distance. A ball over head height is a wide. A ball is not a wide if the striker's own movement causes it.
- **MCC 2022 (Law 22.1.1, from Oct 2022):** judged against where the striker is standing or has stood since the bowler began the run-up, and against a normal guard position [S].
- **ICC trial (27 Jun 2025, men's ODI/T20I):** the batter's leg position at the moment of delivery is the reference. A ball between leg stump and the protected-area marker, extended to the popping crease, is no longer a wide [F].
- **Guide lines:** wide guidelines are about 4 ft 4 in from middle stump, and protected-area lines about 1 ft from middle stump [S, Wisden].
- **IPL Hawk-Eye:**
  - 2023: players could first review wides and no-balls [S].
  - 2024: waist-high no-balls judged automatically by ball height at the popping crease against the batter's pre-measured toe-to-waist height, after 2 years of trials. First case: 1.44 m against a 1.02 m waist [F].
  - 2025: head-high wides use the same method with head height. For off-side wides, "the guideline will move with the batter"; the leg side is excluded [F].
  - 2026: a 1.03 m vs 1.03 m case was given as umpire's call [S].
- **Law 41.7.1:** a no-ball for any delivery passing, or that would have passed, without pitching, above waist height of the striker standing upright at the popping crease [S].
- **Research:** Crick-net (88% accuracy) has been **withdrawn** [F].
- **Phone feasibility:** height at the crease needs a side-on, calibrated phone (the leg-umpire phone) plus a waist height recorded per player, as the IPL does. Wides need pose (feet at delivery) from the behind-bowler phone plus the ball's lateral position at the crease.

### 2.7 Multi-camera handoff, 3-D reconstruction and datasets

- **Unsynchronized multi-camera 3-D ball tracking:** Kim et al. 2019 (baseball pitches; models the capture delay; reported robust in simulation and real tests) [S]. Tamaki & Saito 2014/15 (Japan Soc. Precision Eng.; estimate time offset from trajectories) [S]. "High Frequency 3D Reconstruction from Unsynchronized Multiple Cameras" (staggered cameras give a higher effective frame rate) [S]. That last idea fits several phones well: offsetting capture phases can raise temporal resolution.
- **Multi-view ball tracking in team sports:** EPFL factor graph and Maksai et al. CVPR 2016 (physics constraints; ball hidden by players) [S]. Strathclyde soccer (fusing single-view detections into 3-D) [S].
- **Handoff:** patent US 9641763 (handoff easiest in overlapping views) and patent US 12186643 (predict the ball's entry and set a region of interest in camera 2) [S].
- **Fast small objects:** physics-guided fusion with RGB-D on racquetball reports "up to 70% less ADE" than Kalman [F]. This is the sibling paper of the one 03 cites.
- **Detector baseline:** WASB, code at github.com/nttcom/WASB-SBDT; 5 datasets; cricket not mentioned [F].
- **Datasets:**
  - IEEE DataPort (Karachi): about 3k Test-match red-ball frames plus 6,979 negatives [S]. Already in 03.
  - Many small Roboflow cricket-ball sets, mostly undocumented [S].
  - RacketVision (Nov 2025) and PadelTracker100 (CC BY 4.0, 2026) are good models for annotation formats [S].
  - **No dataset of tennis-ball, tape-ball, street or gully cricket, and none of phone video at high frame rate or with multiple synced views, was found** [S].

### 2.8 Gully-cricket local rules that matter for automated umpiring

From Playo [F], Sportskeeda [F] and others [S]:
- No LBW.
- One-tip-one-hand catches (body support allowed, other hand not).
- Hitting a wall, building, window or car is out.
- Boundary out (six on the full is out; a ball that hits a tree or wall first scores four).
- No runs behind the wicket.
- Trial balls; batters claim "it was a trial" when out first ball.
- The umpire and keeper come from the batting side, which causes bias disputes.
- Re-bowl if too fast.
- Last-man batting with a dismissed teammate as runner.
- Joker player; baby over.

Rules vary by group, and captains agree them before the game [S].

**Product implication:** the app needs a configurable rules engine and should ship with a "gully preset". The neutral, fair umpire is the actual value, since the batting side normally supplies the umpire.

### 2.9 Safety: phones near the pitch

- **Pro stump cams:** Camera Corps V3 (2014) sits inside a regulation stump and is designed for direct hits. It took about 20 direct strikes from fast bowlers in one summer, and the only fix needed was resetting connectors. It is wired over fibre [F].
- **Cheaper:** StumpEye (club stump cam; app-controlled 10 m model) [S, promotional]. Zing club stumps use a "composite layered cylindrical" transparent housing rated for 160 km/h impacts [S, SELF].
- **Rules:** a ball touching a camera on or over the field is a dead ball (ICC clause 20). The third umpire can check contact, and inconclusive means no contact [S].
- **Community guidance:** Cricket Australia's livestream guide only says to put signage around recording equipment and to stop the stream if someone is struck [F]. Coaching guides put the filming phone behind the stumps, about 4 m back [S].
- **I found no guidance on protecting a phone from a ball, and no protective phone mount product for cricket.**
- Implication: phones should sit outside the field of play or behind a net or stump-cam-style shield. A tripod phone hit by a tennis ball is a low but real risk. A phone inside the field also changes the game, because contact means a dead ball.

---

## 3. Feasibility table

| Call | Pro tech | Phone feasibility | Evidence |
|---|---|---|---|
| LBW | Hawk-Eye: 6 cameras at 340 fps (sources conflict); triangulation plus fitted predicted path; umpire's call when the ball centre is outside a zone; no ruling past 300 cm, or 250–300 cm with <40 cm | **Red** as a verdict; **Amber** as an "assist" with a wide uncertainty band | No published phone or two-camera LBW accuracy; pro rules themselves distrust long predictions [F]; tape-ball bounce unpredictable [F, journalistic]; LBW usually not played in gully [F] |
| Edge / caught behind | UltraEdge or Real-Time Snicko (stump mic plus video sync); Hot Spot IR | **Amber** | UMP's second-phone "Audio Recorder" [S]; 97.5% on 40 clips, leather ball, pro mic [F]; no tennis-ball or phone data; sync over distance [CALC] |
| Clean vs grounded catch | Human replay only; soft signal gone in internationals since 2023 [S] | **Red** for grounded catches; **Amber** for gully "one tip one hand" bounce and hand counting | No papers [S]; replays often inconclusive even at pro level [S] |
| Boundary 4 vs 6 / boundary catch | Replay only; inconclusive means no boundary [F] | **Amber/Green** with a boundary phone looking along the line | No papers or products found; simple geometry, but rope or line visibility is needed; gully "boundary out" and wall rules make it useful |
| Run-out / stumping | Replay frame where a bail loses contact; LED wickets (1 ms) [F] | **Amber** (stumping Amber/Red, as in 03) | 2026 "held with complete control" adds a possession check [F]; no bails or crease on the street |
| Wide | Umpire judgement; IPL Hawk-Eye moves the guideline with the batter (off side only) [F] | **Amber** | Law sets no distance [F]; 2025 trial uses leg position at delivery [F]; needs pose plus ball line |
| Waist-high full toss | Hawk-Eye ball height at popping crease vs pre-measured waist (IPL 2024) [F] | **Amber/Green** with a side-on calibrated phone plus a recorded waist height | IPL method is a simple measurement [F]; Crick-net withdrawn [F]; equal-height cases still exist [S] |
| Multi-phone handoff / 3-D | Hawk-Eye synced cameras | **Amber** | Unsynced multi-camera methods exist for baseball and other sports [S]; no cricket or tennis-ball phone dataset [S] |

---

## 4. Corrections and additions to the existing files

1. **03 §1** cites Crick-net [S3] for waist-high no-balls. It was **withdrawn** in Jan 2021 [F].
2. **03 §1** says the current front-foot procedure could not be confirmed. ECB DRS 2026 §2.2.3 mentions matches "where Auto No ball is available" for bowler's feet, checked under Law 21.5 [F]. So automatic front-foot no-ball is standard enough to appear in domestic playing conditions.
3. **01 (UMP)** says "edge-detection based, needs two devices". The App Store snippet says the second device plays an **"Audio Recorder"** role [S]. That makes it direct prior art for multi-phone audio edge detection.
4. **03 "3D / LBW: Red"** is strengthened. Even pro playing conditions refuse to overturn far-from-stumps LBWs [F].
5. **00 Decision 4 (don't lead with LBW)** is strengthened by the gully no-LBW convention [F].
6. Any rules engine must use the **MCC 2026 Laws** (in force from Oct 2026), not the 2017 or 2022 code [F].

## 5. Open gaps (not found)

- Independent cricket LBW accuracy for Hawk-Eye; the MIT/ICC test results.
- Any accuracy figure for phone or two-camera LBW. The single-camera cricket preprint could not be fetched.
- Measured COR, swing and bounce variability for tennis or tape balls on tar or concrete. Mondal 2025 values not read.
- The acoustic signature of tennis or tape ball on a bat, and phone-mic edge-detection data.
- Any automated grounded-catch or boundary detection paper.
- Batter running speed (for frame-rate needs) and Zing timing beyond 1 ms.
- Protective phone mounts for cricket; injury or damage data.
- ISPL rulebook (LBW and technology use).
- Full current text of MCC Law 36, Law 19.7 and Law 22 (2026 edition); lords.org pages did not fetch.
- Current Hawk-Eye cricket camera count and frame rate from Hawk-Eye itself.

## 6. Sources

**Laws and playing conditions**
- ECB DRS 2026 (PDF, read in full) [F]: https://resources.ecb.co.uk/ecb/document/2026/03/24/69fba484-5333-4f28-a161-286d446c10cf/DRS-2026.pdf
- ICC Men's Test App D Protocol 3 [F]: https://www.icc-cricket.com/news/mens-test-match-appendix-d-decision-review-system-drs-and-third-umpire-protocol-3-player-review
- ICC Men's ODI Clause 22 Wide [F]: https://icc-cricket.com/news/mens-odi-match-clause-22-wide-ball
- MCC Ten major changes for 2026 (PDF) [F]: https://www.lords.org/getmedia/72990a68-98cd-4c6e-89ac-a2dce54533ad/Ten-major-changes-to-Laws-for-2026-edition_5.pdf
- MCC Law 36 page (not fetched; 404 or redirect): https://lawsofcricket.lords.org/laws-of-cricket/appeals-dismissals/leg-before-wicket
- Wisden, ICC wide trial 2025 [F]: https://wisden.com/cricket-news/explained-why-icc-trialling-new-wide-ball-rule-help-bowlers-combat-shuffling-batters
- Wisden, 2022 wide law change [S]: https://www.wisden.com/series/tata-ipl-2022/cricket-news/the-small-update-to-the-laws-of-cricket-that-could-have-a-big-change-on-how-wides-are-called
- Wisden, wide-line markers [S]: https://www.wisden.com/series/india-tour-of-australia-2025/cricket-news/explained-what-the-markers-between-the-wide-lines-and-stumps-are-for-aus-vs-ind
- ESPN soft signal scrapped [S]: https://www.espn.com/cricket/story/_/id/37654286/icc-scraps-soft-signal-rule-contentious-catches
- ICC Dead Ball clause 20 [S]: https://www.icc-cricket.com/news/mens-odi-match-clause-20-dead-ball
- ICC explainer, Starc catch [S]: https://www.icc-cricket.com/news/explainer-why-starc-catch-of-duckett-was-ruled-not-out
- Law 41.7 no-ball [S]: https://en.wikipedia.org/wiki/No-ball
- Law 19 boundaries [S]: https://lords.org/mcc/laws/boundaries

**Pro technology**
- Wikipedia Hawk-Eye [F]: https://en.wikipedia.org/wiki/Hawk-Eye
- Wikipedia Decision Review System [F]: https://en.wikipedia.org/wiki/Decision_Review_System
- Wikipedia Snickometer [F]: https://en.wikipedia.org/wiki/Snickometer
- Collins & Evans Hawk-Eye page [F]: https://sites.cardiff.ac.uk/harrycollins/welcome-to-the-hawk-eye-page
- Collins & Evans 2008 paper [S]: https://journals.sagepub.com/doi/abs/10.1177/0963662508093370
- ESPNcricinfo Hawk-Eye pieces (403; snippets only) [S]: https://www.espncricinfo.com/story/a-threat-or-an-advantage-250359 ; https://www.espncricinfo.com/story/keeping-a-close-eye-on-things-136222
- Guinness, Hawk-Eye 500 fps [S]: https://www.guinnessworldrecords.com/world-records/first-broadcast-use-of-hawk-eye-technology
- ESPNcricinfo 2.5 m rule tweak 2011 [S]: https://www.espncricinfo.com/story/world-cup-2011-icc-tweaks-2-5-metre-drs-rule-for-consistency-504570
- ESPNcricinfo wicket zone 2021 [S]: https://www.espncricinfo.com/print/story/1257516
- ICC Loughborough/MIT edge trial Q&A 2015 [F]: https://www.icc-cricket.com/news/qa-with-geoff-allardice-on-the-loughborough-technology-trial
- ESPNcricinfo, ICC ball-tracking test (CVC Ltd) [S]: https://www.espncricinfo.com/print/story/553449
- ODT, MIT testing in Dunedin [S]: https://www.odt.co.nz/node/1214200
- Hot Spot [S]: https://en.wikipedia.org/wiki/Hot_Spot_(cricket) ; https://www.theengineer.co.uk/content/in-depth/heat-seeker
- ICC, BBL stumps light up (Zing, 2012) [F]: https://www.icc-cricket.com/news/bbl-stumps-to-light-up-in-a-world-first
- Zing backyard bails [S]: https://a7.media365.uk/ja/product/zing-backyard-bails
- Wisden Zing club (sponsored) [S]: https://wisden.com/sponsored/bring-some-zing-to-your-club
- ESPN, IPL Hawk-Eye waist-high no-balls 2024 [F]: https://africa.espn.com/cricket/story/_/id/39821063/ipl-hawk-eye-join-hands-end-confusion-waist-no-balls
- ESPN, IPL 2025 Hawk-Eye wides [F]: https://global.espn.com/cricket/story/_/id/44329415/ipl-2025-hawk-eye-tech-judge-side-head-high-wides
- Outlook, GT vs MI 2026 waist-high umpire's call [S]: https://www.outlookindia.com/sports/cricket/gujarat-titans-vs-mumbai-indians-indian-premier-league-2026-waist-high-no-ball-drs-umpires-call-explained
- ESPN, WPL/IPL 2023 wide and no-ball reviews [S]: https://africa.espn.com/cricket/story/_/id/35789643/players-review-field-wide-no-ball-decisions-wpl-ipl-2023

**Papers, preprints and projects**
- Rock et al. 2013, "The 5th Umpire" (PDF read) [F]: https://www.iiisci.org/journal/pdv/sci/pdfs/HCT788TV.pdf
- Crick-net (withdrawn) [F]: https://arxiv.org/abs/1805.05974
- 3D Ball Trajectory from a Single Camera (cricket) [S]: https://www.techrxiv.org/doi/10.36227/techrxiv.176761698.86519755 ; https://www.researchgate.net/publication/410382716
- Canterbury 2009 stereo honours report [S]: https://www.csse.canterbury.ac.nz/research/reports/HonsReps/2009/hons_0908.pdf
- Homemade cricket DRS blog [F]: https://richdoescomputerthings.blogspot.com/2020/09/homemade-cricket-drs.html
- Patent GB2357207A [S]: https://patents.google.com/patent/GB2357207A/en
- Where Is The Ball (2025) [F]: https://arxiv.org/abs/2506.05763
- Physics-guided fusion, racquetball [F]: https://arxiv.org/abs/2510.20126
- WASB-SBDT [F]: https://arxiv.org/abs/2311.05237
- Kim et al. 2019, unsynced baseball [S]: https://www.semanticscholar.org/paper/Precise-3D-Baseball-Pitching-Trajectory-Estimation-Kim-Ra/100e8f672d0f1567b445cf2319afb7dbb5fe830e
- Tamaki & Saito [S]: https://www.researchgate.net/publication/281562946_Reconstructing_the_3D_Trajectory_of_a_Ball_with_Unsynchronized_Cameras
- EPFL multi-camera ball tracking [S]: https://infoscience.epfl.ch/record/217959/files/1862.pdf?version=1
- Maksai et al. CVPR 2016 [S]: https://openaccess.thecvf.com/content_cvpr_2016/papers/Maksai_What_Players_Do_CVPR_2016_paper.pdf
- Strathclyde soccer multi-view [S]: https://strathprints.strath.ac.uk/29261/1/mva_soccer_rev7.pdf
- Patents US 9641763 and US 12186643 [S]: https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/9641763 ; https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/12186643
- RacketVision [S]: https://arxiv.org/pdf/2511.17045
- PadelTracker100 [S]: https://pmc.ncbi.nlm.nih.gov/articles/PMC12926558/
- Roboflow cricket catch [S]: https://universe.roboflow.com/esrstn/cricket-catch

**Ball physics**
- Mondal et al. 2025 (IJHMSS; fetch failed with certificate error) [S]: https://www.hrpub.org/journals/article_info.php?aid=15572
- Univ. Sydney physics of cricket (fetch timed out) [S]: https://www.physics.sydney.edu.au/~cross/cricket.html
- Howard, Cambridge thesis [S]: https://www-geo.eng.cam.ac.uk/sites/default/files/howard.pdf
- ITF technical booklet 2023 [S]: https://www.itftennis.com/media/4420/2023-technical-booklet.pdf
- Wikipedia Tape ball [F]: https://en.wikipedia.org/wiki/Tape_ball
- Swing review, *Flow* 2024 [S]: https://www.cambridge.org/core/product/389B2E66A420FF51FAB3EC2186AFE0AE/core-reader

**Gully rules, products and safety**
- Playo gully cricket rules [F]: https://blog.playo.co/gully-cricket-rules/
- Sportskeeda 10 gully rules [F]: https://sportskeeda.com/cricket/10-rules-gully-cricket
- Sportskeeda gully guide [S]: https://www.sportskeeda.com/cricket/comprehensive-guide-to-gully-cricket-india
- Tennis-ball tournament "LBW not applicable" (Scribd) [S]: https://www.scribd.com/document/596119559/SLC-T20-Championship-R-R
- K-State "Super Six" rules [S]: https://www.k-state.edu/icc/Super%20Six%20Cricket%20Tournament%20Rules.pdf
- ISPL rules overview [S]: https://business-standard.com/amp/cricket/news/indian-street-premier-league-toss-to-powerplay-rules-format-explained-124030800368_1.html
- UMP App Store (direct fetch 404; snippet) [S]: https://apps.apple.com/nz/app/ump/id1459216013
- Camera Corps stump cam V3 [F]: https://www.sportsvideo.org/2014/09/10/camera-corps-maintains-focus-on-innovation-with-version-3-cricket-stump-cam/
- StumpEye (promotional) [S]: https://www.thecricketer.com/Topics/promotional-feature/stumpeye_quality_cost_effective_camera_solution_cricket_clubs.html
- Cricket Australia livestreaming guidance [F]: https://play.cricket.com.au/community/resources/player-safety/livestreaming-digital
