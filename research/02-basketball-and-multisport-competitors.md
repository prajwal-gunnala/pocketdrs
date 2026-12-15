# PocketDRS: Basketball and multi-sport AI tracking / officiating competitors

Research date: 2026-12-15. Method: web search plus page fetches (App Store listings, vendor pages, GitHub, PDFs). Only facts seen in a source are stated. Anything not confirmed is marked **unverified**. App Store listing dates may be cached or storefront-specific, so re-check before quoting in a pitch.

## 1. Summary

- No product found that detects **travelling or double dribble** on a phone and ships to consumers. The only travel / double-dribble work found is academic or hobby: a UGM thesis (2023), a student IRJET paper (2024) and a GitHub project (ayushpai/AI-Basketball-Referee). None reports usable accuracy numbers (see section 5).
- Phone basketball tracking exists and is mature for **makes/misses and shooting stats**: HomeCourt (NEX Team), SportsVisio, ShotAI, Highlight Factory. None advertises travel, double-dribble or foul calls.
- Hardware-heavy basketball systems (Noah, ShotTracker, Pixellot, PlaySight) are aimed at teams and schools and priced in the thousands. Noah is publicly quoted at $2,600 up front plus $100/month for a half-court school package.
- The real **phone-only AI officiating** precedent is in racquet sports: SwingVision (single camera line calls, reported 97% on close calls, tested at USTA events), eyes3 (tennis, pickleball, padel, volleyball, badminton), and Line Umpire (tennis, fully on-device, free).
- Pro basketball officiating tech is multi-camera and venue-installed: NBA automated officiating (out-of-bounds, goaltending, announced Oct 2025) and FIBA's Instant Replay System plus the FIBA/Genius Sports AI partnership through 2035.
- Kabaddi: no AI officiating product or paper found (only a speculative Outlook India commentary).
- Biggest strategic threats: (1) SwingVision / eyes3 expanding into basketball or officiating; (2) HomeCourt or SportsVisio adding violation detection, since they already have the user base, ball detection and pose; (3) Apple/Google on-device vision primitives lowering the barrier for hobby projects (the open-source repo already does travel/double dribble with YOLO plus pose).

## 2. Comparison table

| # | Product | Company / country | Hardware | Makes/misses | Shot location | Travel / double dribble | Fouls | Line calls | Price (public) | Status |
|---|---|---|---|---|---|---|---|---|---|---|
| 1 | HomeCourt | NEX Team Inc. (country unverified; US-based per SI coverage) | iPhone/iPad (+Apple Watch), no sensors | Yes (shooting %) | Unverified on listing | No | No | No | Free tier; Plus $7.99/mo or $69.99/yr (US listing) | Live; listing last updated 01/20/2022 (v3.34), so maintenance activity unverified |
| 2 | ShotTracker | ShotTracker (US; country not on pages fetched) | Rafter anchors + sensor ball + player tags | Yes (shot charts, box scores) | Yes (shot charts) | No | No | No | Quote only; 2014 consumer kit was $150 | Site shows (c) 2025; current operating status unverified |
| 3 | Noah Basketball | Noah Basketball (US; country inferred from 1-888 number and US press) | Backboard-mounted sensor(s) / multiple 4K cameras (Pro) | Not stated directly on product page | Rim maps, arc, depth, left/right | No | No | No | Half court: $2,600 + $100/mo (HS). Pro: contact | Live; 1 billion shots milestone (2026 press release) |
| 4 | SportsVisio (SV Hoops) | Sports Visio, Inc. (country unverified) | Any phone video, upload to cloud | Yes | Not stated | No | No | No | Free (no IAP listed) | Live; v6.18.1 |
| 5 | ShotAI Basketball Trainer | Individual developer (listed as YaoZhenxing; country unverified) | iPhone/iPad iOS 18+ | Yes | Court positioning (optional) | No | No | No | $2.99/mo or $24.99/yr | Live; mostly on-device ("primarily") |
| 6 | Highlight Factory | Unverified (listing fetch failed) | Phone | Search snippet says makes and misses | Unverified | No (not mentioned) | No | No | Unverified | Live per search snippet; **unverified** |
| 7 | Pixellot | Pixellot (Israel, widely known; not confirmed in fetched sources) | Fixed multi-camera array | Stats via analytics (Vidswap) | Unverified | Not mentioned | Not mentioned | No | Not public | Live; claims FIBA approval for automated broadcasting (vendor claim) |
| 8 | PlaySight | PlaySight Interactive (country unverified) | Installed cameras | Auto tracking/scoring (SmartTracker, SmartScore per SourceForge) | Unverified | Not mentioned | Not mentioned | Not for basketball | Not public | Live |
| 9 | SwingVision | SwingVision, Inc. (US inferred, unverified) | One phone (plus optional iPad/Watch); tripod/fence mount | n/a | Ball depth / placement | n/a | n/a | Yes: tennis, pickleball, padel | Pro $14.99/mo or $179.99/yr; other tiers shown up to $499.99/yr (currency unstated) | Live; 4.7/5 from 309 ratings; ITF certification sought |
| 10 | eyes3: AI LineCall and VAR | Infinity Cube Limited (country unverified) | Phone only | n/a | n/a | n/a | n/a | Yes: tennis, pickleball, padel, volleyball, badminton | $71.99-$119.99 Starter; $359.99-$599.99 Professional (per year) | Live; only 4 ratings (4.0) |
| 11 | Line Umpire | ApplicVision AB (Sweden inferred from "AB", unverified) | iPhone/iPad/Watch, up to 8 devices per session | n/a | n/a | n/a | n/a | Yes: tennis, one line per device | Free | Live; last version 3.0 (06/22/2022); fully on-device |
| 12 | Balltime AI | Balltime LTD (country unverified) | Phone video | Volleyball stats | n/a | n/a | n/a | No | Free + IAP ($14 to $349.99) | Live; volleyball only, analytics not officiating |
| 13 | FairPlay (Devpost) | Student hackathon team | Phone camera | n/a | n/a | n/a | n/a | Yes: pickleball, badminton, volleyball; <500 ms claimed | n/a | Prototype, not a shipping app |
| 14 | NBA automated officiating | NBA (US) | Arena cameras and sensors | n/a | n/a | No | No | Out-of-bounds, goaltending | n/a | In use since 2025-26 season (Replay Center) |
| 15 | FIBA IRS + Genius Sports AI | FIBA (Switzerland, inferred), Genius Sports, EVS (Xeebra) | Venue multi-camera review | n/a | n/a | n/a | n/a | n/a | n/a | IRS in use since 2010; AI partnership announced Dec 2023 through 2035 |
| 16 | AI-Basketball-Referee (open source) | ayushpai (individual) | Webcam or video file | Ball detection only | n/a | Yes (rule-based) | No | No | Free | 365 stars, 68 forks; no metrics |

## 3. Per-product notes

### HomeCourt (NEX Team)
- Uses device camera to track shots and moves (jump shots, crossovers); computes shooting %, release time, dribble speed, vertical jump. No special balls or sensors. Works on iPhone, iPad, Apple Watch (iOS 12+).
- Pricing conflict: US App Store listing shows HomeCourt Plus $7.99 monthly / $69.99 yearly; another storefront showed $7.49 / $62.99. The fetched US listing says the free tier includes 100+ drills and unlimited shot tracking, whereas SI (2018) said 300 free shots per month. Treat free-tier limits as **unverified**.
- Listing last updated 01/20/2022 (v3.34). Whether the product is actively developed in 2026 is **unverified**.
- Source: App Store listing; SI 2018 article.

### ShotTracker
- Three components: rafter anchors mapping the court in 3D, sensor-enabled ball (Spalding, Wilson, Nike, Under Armour listed), player sensors. Outputs shot charts, box scores, lineups. Install takes 2 to 3 days. Price by custom quote.
- A fetched page shows (c) 2025 and "Lorem ipsum" placeholder text. No report of closure found, but no confirmation of 2026 operations either: **unverified**. Do not confuse with 94Fifty (Info Motion Sports), which filed for bankruptcy in 2016 and is a different company.

### Noah Basketball
- Backboard sensor system giving instant verbal feedback on arc, depth, left/right; Rim Maps; auto-tags shooters without wearables. Pro system: multiple 4K cameras, 3-second clip of every shot, exclusive to pro/college teams. Cheaper Noahlytics half-court package: $2,600 activation (one basket) + $100/month data charge, hardware owned by Noah. Backboard page lists a $1,200/year service fee for high schools (up to two systems). Financing available.
- Adoption claims (Business Alabama): 28 of 30 NBA teams, 200+ college programs, 1,000+ high schools. 2026 press release: 1 billion shots tracked.
- Makes/misses not stated explicitly on product page.

### SportsVisio (SV Hoops)
- Upload game video; AI returns shots made, 2s/3s, rebounds, steals, highlights. Cloud processing implied by "send your videos to us" (review wording). Free per listing. iOS 15+; release notes mention Android fixes.
- Closest "phone video to stats" competitor, but upload-based, not live and not offline.

### ShotAI - Basketball Trainer
- Ball tracking and shot detection on recorded/imported video, make/miss clips, optional form and court positioning analysis. "Analysis runs primarily on your iPhone"; version notes mention cloud AI analysis. $2.99/mo or $24.99/yr. iOS 18+. This is the nearest on-device make/miss rival.

### Highlight Factory
- Search snippet: scans game film, finds plays, identifies shot attempts (makes and misses), player tagging. Listing fetch failed (HTTP 429), so details **unverified**.

### Pixellot and PlaySight
- Pixellot basketball camera: multi-camera array, auto-zoom, claims to be the only FIBA-approved fixed and mobile solution for automated basketball broadcasting (vendor claim). Vidswap analytics. Pricing not public.
- PlaySight: automatic production and tracking, covers basketball among many sports; SmartTracker / SmartScore (SourceForge listing). Pricing not public. Neither claims violation calls.
- Veo: found only on aggregator pages; basketball stat capability **unverified**. SmartHoop: nothing found.
- Hudl: no automatic AI basketball product confirmed in my searches (Hudl's stat glossary defines violations but that is human tagging); **unverified**.

### SwingVision
- Single phone camera; line calls (tennis, pickleball, padel), stats, highlights. Tennis.com (Dec 8, 2024): 97% of calls correct within 10 cm of a line vs 90% for humans; four USTA Southern California tournaments; about $10 per match vs multi-camera Play/Replay; limitations: needs staff, dependable Wi-Fi, spare batteries, single camera sometimes cannot make a call; seeking ITF certification. Free tier allows 8 hours HD recording per month (update notes). Described as official player/ball tracking app of Tennis Australia, LTA and ITA. iOS 18+, A12 or newer.
- Most important analogue: it proves the "one phone as electronic line judge" model is accepted in amateur competition, and it has the engineering to expand sports.

### eyes3
- Claims in/out calls on regular phone, no extra hardware, for tennis, pickleball, padel, volleyball, badminton. Only 4 ratings, so market traction is **unverified**. Accuracy claims are developer marketing, not independently validated.

### Line Umpire
- Tennis only, one line per device (up to 8 devices per session), flash and sound on out ball, on-device, no internet. Free. Last version listed June 2022.

### Balltime AI
- Volleyball video analytics (players, actions, stats, removes downtime), not officiating. In-app purchases listed up to $349.99.

### FairPlay (Devpost "CalledIt/FairPlay" prototype)
- Phone camera ball tracking and bounce detection, IN/OUT calls for pickleball, badminton, volleyball; YOLO plus OpenCV on Python backend; <500 ms latency claimed. Prototype only. The Devpost page returned 403, so details come from search summaries: treat as **unverified** beyond that.

### NBA automated officiating
- Cameras and sensors with ML track objects and players; handles sideline/baseline out-of-bounds and goaltending on blocked shots; computer-generated explanation images (AP-syndicated article, Oct 14, 2025). Vendor not named in the source. A report says a goaltending / basket-interference tool debuted in the Replay Center at start of 2025-26 (secondary report). A Defector piece describes further "3D mesh" plans and ref wearables (details unverified, I did not fetch it).

### FIBA
- Instant Replay System (since 2010 World Cup), EVS Xeebra for 2019 World Cup. FIBA-Genius Sports partnership through 2035 covers AI automated data collection, video production, optical player tracking, automated officiating and broadcast augmentation tools. No travel/double-dribble product announced in sources found.

## 4. Open-source and hobby projects

| Project | Link | Notes |
|---|---|---|
| AI-Basketball-Referee (ayushpai) | https://github.com/ayushpai/AI-Basketball-Referee | Custom YOLO ball detector trained on 3,000 annotated images; YOLO pose keypoints; rule-based travel (steps without dribble, distance without dribble/pass) and double dribble (dribble, stop, dribble again). Python 3.11, ultralytics, webcam or file. No metrics, thresholds, or license stated. 365 stars. |
| chonyy/AI-basketball-analysis | https://github.com/chonyy/AI-basketball-analysis | Shot analysis with OpenPose; non-commercial research license per search result; not violations. |
| Roboflow 3-second violation tutorial (Jul 2025) | https://blog.roboflow.com/detect-3-second-violation-ai-basketball/ | YOLOv11 + SAM2 + court keypoints + timer. Tutorial, not product. |
| Hackster "AI Basketball Referee Detects Traveling" | https://hackster.io/news/ai-basketball-referee-detects-traveling-ed1ed45f8ccd | Page returned 403; per search summary uses a phone strapped to the leg to count steps, single player only. Details unverified. |

## 5. Academic papers

| Title | Year | Link | Method | Reported accuracy |
|---|---|---|---|---|
| Spatio-Temporal Action Verification of Basketball Travelling Dribble Violation Using Mediapipe-YOLO-LSTM Framework (H. B. Wicaksono, Wahyono), Universitas Gadjah Mada thesis; search result says also IWIS 2023 | 2023 | https://etd.repository.ugm.ac.id/home/detail_pencarian_downloadfiles/1208245 | MediaPipe pose + YOLO (YOLOv7) + LSTM | **Not found.** Fetched PDF contained only the reference list. A search summary says the thesis reports a YOLOv7 mAP and MediaPipe inference time but figures were not seen. |
| Basketball Virtual Referee (Banarase, Gawande, Kale, Mahalle), IRJET Vol. 11 Issue 3 | Mar 2024 | https://www.irjet.net/archives/V11/i3/IRJET-V11I3199.pdf | YOLOv8 ball/player detection plus pose estimation for double dribble and travel | No violation-level accuracy found. Only detector stats seen in text (ball class 97%, player class 93% in a classifier statement). Low-tier venue; treat as weak evidence. |
| Fine-grained action recognition for basketball foul detection (Lin, Tsai, Chou), IEEE | 2021 | cited in UGM thesis references; link not verified | Action recognition | **unverified** (not read) |
| Machine-vision foul classification, Int. J. Computational Intelligence Systems | Mar 2024 | https://doaj.org/article/0db909d0f5b4421880d35d06dfc0197d | Machine vision; claims to outperform existing methods | Not read (403). **unverified** |
| FST.ai: AI-Enhanced Precision in Sport Taekwondo | 2025 | https://arxiv.org/abs/2507.14657 | Pose-estimation decision support for head-kick scoring; names basketball as a possible adaptation | Not read for figures |

No public labeled travelling/double-dribble video dataset was found. That absence is itself a gap: PocketDRS would have to build its own labeled data.

## 6. Gap analysis

### What is missing in the market
1. **Phone-based travel / double-dribble detection**: nobody ships it. Only a thesis, a student paper and a GitHub repo, none with published accuracy.
2. **Offline, on-device, multi-sport referee**: Line Umpire is on-device but tennis-only and one line per device. SwingVision and eyes3 are the multi-sport phone leaders but are line-call and tracking focused, and SwingVision's tennis test needed Wi-Fi and staff. SportsVisio is upload-based.
3. **Basketball officiating for amateurs**: Noah and ShotTracker are coaching/stat tools costing thousands; pro officiating AI (NBA, FIBA) is arena-installed. No low-cost review layer exists for pick-up, school or club games.
4. **Single product spanning basketball violations plus line calls (volleyball, badminton, tennis) plus kabaddi**: no vendor does this. Kabaddi has no AI officiating product found at all.
5. **Make/miss plus shot chart plus violations in one app**: makes/misses exist (HomeCourt, ShotAI), violations do not.
6. **Transparent accuracy**: eyes3 and others give marketing claims; only SwingVision has a published third-party-style figure (97% within 10 cm).

### Most serious threats (ranked)
1. **SwingVision**: proven single-phone officiating, 97% claim, governing-body partnerships, ITF certification effort, subscription revenue. Expansion to basketball or more sports is plausible (speculative; nothing found saying so).
2. **HomeCourt (NEX Team)**: owns basketball ball/pose tracking and a large user base; adding travel/double dribble would be incremental. Listing shows no update since 2022, which lowers near-term threat but not capability.
3. **eyes3**: already multi-sport (incl. volleyball and badminton), phone-only. Weak traction visible (4 ratings).
4. **Pro/league tech filtering downward**: NBA automated officiating and the FIBA-Genius Sports AI roadmap could produce licensed amateur products, but would be camera-installation based.
5. **Open-source DIY**: ayushpai repo shows the rule-based approach is cloneable by anyone with YOLO plus pose; the moat must be accuracy, validated datasets and UX, not the idea.
6. **Noah / Pixellot / PlaySight / Veo** extending into violation detection: possible but they sell hardware to institutions, a different segment.

### Risks to PocketDRS claims
- Travel and double dribble depend on subtle rule interpretation (gather step, pivot foot, euro step); no public benchmark exists, so accuracy claims need own data and clear "assist, not final ruling" framing.
- SwingVision's own test notes a single camera sometimes cannot make a call; occlusion in basketball will be worse.
- Do not cite "offline" as unique without caveat: Line Umpire is already fully on-device (tennis).

## 7. Sources

- HomeCourt App Store (US): https://apps.apple.com/us/app/homecourt-basketball-training/id1258520424
- SI 2018 HomeCourt: https://www.si.com/nba/2018/08/17/homecourt-app-steve-nash-jeremy-lin-mark-cuban-nets-duke
- ShotTracker FAQ: https://www.shottracker.com/faq
- ShotTracker 2014 pricing coverage: https://newatlas.com/shottracker-tracks-basketball-players-performance/34872 ; https://www.engadget.com/2014-11-19-shot-tracker-launch.html ; https://www.axios.com/2017/12/15/march-madness-gives-sports-tech-startup-its-shot-1513301067
- ShotTracker funding: https://sports.yahoo.com/shottracker-raises-11-million-sights-105510251.html ; https://pitchbook.com/profiles/company/61437-16
- 94Fifty bankruptcy (different company): https://www.si.com/media/2016/06/24/russell-94fifty-smart-basketball-nba
- Noah product: https://noahbasketball.com/product
- Noah half-court pricing: https://www.noahbasketball.com/noahlytics-pricing-half-court
- Noah Backboard / financing / 1B shots: https://www.noahbasketball.com/backboard ; https://www.noahbasketball.com/financing ; https://www.yourvalley.net/stories/noah-basketball-surpasses-1-billion-shots-tracked,748419
- Noah adoption: https://businessalabama.com/john-carter-and-the-noah-basketball-system-team-use-computer-data-to-improve-basketball-shooting/
- Noah pricing interview: https://frontofficesports.com/how-noah-basketball-is-perfecting-amateur-and-professional-jump-shots-in-real-time
- SportsVisio: https://apps.apple.com/us/app/sv-hoops/id1611231433
- ShotAI: https://apps.apple.com/app/id6760011504
- Highlight Factory (search snippet only): https://apps.apple.com/app/id6733216494
- Balltime AI: https://apps.apple.com/ke/app/balltime-ai/id6450258692
- Pixellot / PlaySight / Veo: https://www.pixellot.tv/?p=33318 ; https://playsight.com ; https://playsight.com/automated-production ; https://sourceforge.net/software/product/PlayReplay/ ; https://www.toolify.ai/alternative/veo-co
- SwingVision listing: https://apps.apple.com/au/app/swing-tennis/id989461317
- SwingVision test: https://www.tennis.com/news/articles/fair-play-swingvision-puts-its-electronic-line-calling-to-the-test-in-tournament-play
- eyes3: https://apps.apple.com/us/app/eyes3/id1478586247
- Line Umpire: https://apps.apple.com/us/app/id1592978649
- FairPlay (Devpost): https://devpost.com/software/calledit
- NBA automated officiating: https://www.clickondetroit.com/sports/2025/10/14/its-called-automated-officiating-the-nba-is-utilizing-it-to-get-even-more-calls-right/ ; https://defector.com/what-referees-really-think-about-automated-officiating-coming-to-the-nba ; https://www.scientificamerican.com/article/ai-is-helping-referee-games-in-major-sports-leagues-but-limitations-remain/
- FIBA IRS / Genius Sports: https://www.fiba.basketball/news/fiba-strategic-partnership-with-genius-sports-to-deliver-next-gen-ai-powered-technology-for-leagues-and-national-federations-through-2035 ; https://evs.com/xeebra-earns-its-officiating-stripes-fiba-basketball-world-cup-2019 ; https://about.fiba.basketball/en/services/equipment-and-venue/106-approved-basketball-software/119-instant-replay-systems-irs
- Kabaddi commentary: https://www.outlookindia.com/hub4sportstech/can-robot-and-ai-umpires-improve-cricket-kabaddi-in-india
- UGM thesis: https://etd.repository.ugm.ac.id/home/detail_pencarian_downloadfiles/1208245
- IRJET Basketball Virtual Referee: https://www.irjet.net/archives/V11/i3/IRJET-V11I3199.pdf ; https://issuu.com/irjet/docs/irjet-v11i3199
- AI-Basketball-Referee: https://github.com/ayushpai/AI-Basketball-Referee
- AI-basketball-analysis: https://github.com/chonyy/AI-basketball-analysis
- Roboflow 3-second tutorial: https://blog.roboflow.com/detect-3-second-violation-ai-basketball/
- Hackster traveling project: https://hackster.io/news/ai-basketball-referee-detects-traveling-ed1ed45f8ccd
- Foul-detection paper (DOAJ): https://doaj.org/article/0db909d0f5b4421880d35d06dfc0197d
- FST.ai taekwondo: https://arxiv.org/abs/2507.14657
- GSU cricket thesis (grassroots officiating, embargoed to 2028): https://scholarworks.gsu.edu/entities/publication/1b5e09e6-4752-4b75-aa86-5af9dd24b91f
