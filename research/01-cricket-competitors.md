# 01 - Amateur / Grassroots Cricket Decision-Review and Ball-Tracking Competitors

Research date: 2026-12-15. Method: web search plus page fetches. Anything not found in a source is marked "unverified" or "not stated". Press-release claims are flagged as company claims.

## 1. Summary

- The Harvard-founded startup is **Fulltrack AI** (legal entity listed on the App Store as MAIDEN AI, INC). It is the only one found that is live in a real grassroots league with a phone-based DRS (Darwin, Australia, women's first-grade trial, April 2026). Its review is LBW-focused. No-ball, run-out and stumping coverage was not found.
- **UMP** (Backyard Technology Enterprises Pty Ltd, Australia) is the only direct "phone DRS for street cricket" found. It is edge-detection based, needs two devices, and its listing shows a last update around Sept 2021 (stale).
- **HowzApp** (new, 2026) does LBW from a single uploaded 4K/60fps video with 4-corner pitch calibration. It is tiny and unproven.
- Pro-grade cloud or camera DRS vendors (**Khel.ai**, **V6 Sports**) claim no-ball, run-out and stumping automation, but need installed or high-frame-rate cameras and target leagues, not street cricket.
- Coaching and analysis apps (**Fulltrack**, **Ludimos**, **SPEEDUP**, **CricVision**, **PitchVision**, **StanceBeam**) do speed, pitch maps and batting analysis, not umpire decisions.
- **CricHeroes** (scoring, 4.7 stars from 794 ratings on the US store) has AI highlights and AI insights. No DRS or review feature was found.
- One Third Umpire ($0.99) is a manual video-replay recorder with no AI.
- Nobody found offers the following combination: single phone, offline, on-device, covering no-ball plus run-out plus stumping, with explainable replay and confidence, and multi-sport.

## 2. Comparison table

| # | Product | Company / country | Category | Hardware | Decisions covered | Pricing (as found) | Platform | Status | 
|---|---|---|---|---|---|---|---|---|
| 1 | UMP | Backyard Technology Enterprises Pty Ltd, Australia | Phone DRS | 2 devices (listing says two devices required to record) | Edge detection (DRS); LBW and others unverified | Free + IAP (amounts not retrieved) | iOS (iPhone/iPad/Mac) | Last update ~Sept 2021, v1.1.0; unavailable in French store |
| 2 | Fulltrack AI | MAIDEN AI Inc (Harvard-founded), US; trial in AU | Ball tracking + LBW review + analytics | 1 phone (tripod behind bowler); chest-mounted camera in the DRS trial | LBW (3D trajectory), speed, swing, spin, pitch map | Free + IAP listed $19.99 to $479.99 (Coach+ $149) | iOS (Android unverified) | Active: v4.9.1, Dec 2026 |
| 3 | HowzApp: 4K Ball Tracking and DRS | Apoorva Varadarajan (seller), India/unverified | LBW review from video | 1 iPhone/iPad, 4K at 60fps, white ball, tap 4 pitch corners | LBW (OUT / NOT OUT / UMPIRE'S CALL) | Free | iOS | New; no ratings; no date shown |
| 4 | Khel.ai (Khel Lite / Khel Pro) | Khel.ai, India | Cloud DRS for leagues | Permanent on-ground installation; specs not stated | LBW, edge (NickSense), auto no-ball, wides, run-out, stumping, speed (Khel Pro claims) | Not public | Cloud service | Nov 2026 PR; deployments in Oman and Indian leagues (company claim) |
| 5 | V6 Sports DRS | V6 Sports Pvt Ltd, India | Pro/league DRS | High-frame-rate cameras (specs unstated) | No-ball, sound-based edge, 3D LBW, stumping, run-out, short run | Not public | Service | Press release July 2025; "700+ matches" is a company claim |
| 6 | Paul Hawkins bat sensor + phone app (Hawk-Eye inventor) | UK | Club edge/LBW concept | Coin-sized bat sensor (~GBP 25 reported) + umpire-worn phone | Edges; LBW anticipated | ~GBP 25 sensor (2016 reports) | Phone app | 2016 coverage only; no later rollout found (unverified) |
| 7 | PitchVision | PitchVision (UK/SA; sold via miSport) | Net coaching system | Smart-net sensors and cameras; PV/ONE, Coach Edition (PC) | Speed and ball data; "umpire in the nets" article exists | Quote-based; one old report of Rs 6.5 lakh for an advanced kit | Hardware + software | Active (Christmas sale page; year unconfirmed) |
| 8 | Ludimos | Ludimos B.V. | Phone ball tracking/analysis | 1 phone; wristband (pre-order) | Speed, line and length, pitch map, stump arrival, run-up, batting | Free + IAP $4.99 to $19.99 tiers | iOS | v6.5.1, Dec 7 (year unshown) |
| 9 | SPEEDUP Cricket | Michel Narozny | Speed radar app | Phone/tablet (2 devices for Motion Tracker) | Speed, 2D/3D trajectory | Free + premium $3.99/mo, $19.99/6mo, $29.99/yr | iOS | v7.4, Dec 19 2025 |
| 10 | CricVision | Bosc Tech Labs, India | Batting shot analysis | Phone on tripod behind stumps | Shot analysis, pitch map | Free + subs $4.99 to $399.99 | iOS | v1.2.1, recent |
| 11 | StanceBeam Striker | StanceBeam, Bengaluru, India (with Kookaburra) | Bat sensor | Bat-handle sensor + phone | Bat speed, power, angles (no umpire decisions) | Rs 7,999 reported (date unclear) | iOS/Android | Sold via Kookaburra AU; current status unverified |
| 12 | One Third Umpire | Leigh McLean (RoughIdeaSoftware) | Manual replay + scoring | 1 iPhone (+ Apple Watch) | Manual review of run-out/stumping videos, slow-mo | $0.99 | iOS | v2.10.2 (Jul 1, year unshown) |
| 13 | CricHeroes | CricHeroes Pvt Ltd, India | Scoring + community | Phone | None (AI highlights, AI insights only) | Free + Pro $9.99/mo to $69.99 | iOS/Android | Active, v26.12.1 Dec 3 |
| 14 | Cricket LBW - Umpire's Call | Impact Unified AB | Game, not a tool | Phone | Game | Free + IAP | iOS | Last update 2023 (not a competitor) |
| 15 | kafle1/drs (open source) | Individual, MIT | Upload-based LBW prototype | Server + uploaded video | LBW with confidence | Free | Web | 2 stars; hobby |
| 16 | Spektacom PowerBat | Spektacom, India | Bat sensor | Chip in bat | Bat analytics | Not retrieved | - | Only seen in cross-references; unverified |

## 3. Per-product notes

**Fulltrack AI.** Founded 2021 by Harvard Cricket Club alumni (Yahoo Sports names Vivek Jayaram CEO, Arjun Verma, Brogan McPartland; another outlet calls Verma CEO, so titles conflict). Origin: Harvard and MIT club captains in Cambridge, MA. App: 3D ball trajectories, pitch maps, bowling speed/swing/spin, shot data, cloud storage, 120fps/1080p filming. App Store: v4.9.1, 4.3 stars from 41 ratings, reviewers complain about pricing. Two University of New England studies found it overestimates speed vs radar. DRS trial: Northern Territory Cricket, Darwin, April 2026; 2 challenges per innings; 2D detection plus physics to build 3D path; about 1M deliveries training data; ~85% agreement with umpires (ITWire); Nightcliff club opted out over cost; pricing for the DRS not stated. Also partnered with European Cricket Network (search result only; page not fetched). Most serious competitor.

**UMP.** Described as DRS (edge detection) for street, beach, backyard, indoor and competition cricket; two devices; users have 30 seconds after a delivery to review (secondary search summary); can share challenges socially. About 4.5 stars from 38 ratings (Australian store, via Appfollow). Current store page returned 404 on direct fetch, so details are from search snippets. Appears dormant.

**HowzApp.** Requires 4K/60fps, white ball only, user taps pitch corners and top of off stump visible at start. Yellow visible path, red predicted path. 343 KB size. Single-purpose LBW.

**Khel.ai.** Backed by IIT Madras and others; founders Vivek Gawri and Vaibhav Arora. Khel Lite cloud DRS with permanent installs; Khel Pro includes NickSense edge detection. Deployments listed in press release only. Independent verification: none.

**V6 Sports.** Advertorial release; certification body not named; Dartfish FIFA certification belongs to Dartfish.

**Hawkins bat sensor.** 2016 launch coverage (Sky Sports, cricket.com.au, Dawn, ESPNcricinfo link returned 403). Umpire wears phone to film; sensor detects snicks. Critic: depends on the umpire owning a phone.

**PitchVision.** Net-based system; pricing via miSport; a PitchVision site article titled "PitchVision Becomes Umpire in the Nets" exists (not fetched; domain failed DNS during fetch). Digit article cites Rs 6.5 lakh (undated).

**Ludimos, SPEEDUP, CricVision.** Coaching and speed tools. Ludimos reviewer reported calibration problems. Ludimos wristband is pre-order only.

**StanceBeam.** Bat-sensor with 9-axis sensors; not relevant to umpiring.

**CricHeroes.** AI insights for PRO members (March 2026 blog) and auto highlights. Large installed base makes it a distribution threat if it adds review.

**Not found:** Any Hawk-Eye-branded low-cost grassroots ball tracker (searched; none confirmed). An open-source or PWA tool for no-ball/run-out was mentioned in a search summary, but the repo fetched (kafle1/drs) is LBW only.

## 4. Gap analysis

What nobody found offers (all together):
1. **Non-LBW decisions on a phone.** Front-foot no-ball, run-out and stumping are claimed only by pro/cloud vendors (Khel Pro, V6) with installed cameras. Phone apps found cover LBW (Fulltrack, HowzApp) or edge (UMP).
2. **Single phone, live, on-device.** Fulltrack uses one phone but its DRS trial used a chest-mounted camera and is cloud-centric; HowzApp needs an uploaded 4K clip and manual calibration; UMP needs two devices.
3. **Offline operation.** Not stated by any commercial competitor. The only offline claim found was an open-source PWA (unverified). Fulltrack stores data in the cloud.
4. **Explainable replay with confidence.** HowzApp shows Umpire's Call and a predicted path; the open-source project outputs a likelihood. No commercial product was found showing a confidence value with a rationale for no-ball or run-out.
5. **Multi-sport.** Everything found is cricket-only.
6. **Street-cricket price and friction.** Fulltrack's own Darwin trial showed cost resistance; top tiers are $149 to $479.99.

Most serious threats (ranked):
1. **Fulltrack AI**: Harvard team, funded product with 4.9.x app, real league deployment, Cricket Australia interest (per press), single-phone tracking. Could add no-ball or run-out; LBW is harder, so PocketDRS should not lead with LBW.
2. **CricHeroes**: distribution (794+ ratings, huge amateur base), AI team; one feature away from review.
3. **Khel.ai / V6**: could push down-market with cloud DRS, but need installed cameras and are B2B.
4. **UMP / HowzApp**: low threat now (stale or tiny), but show the concept exists, so no patent or novelty moat on the idea itself.

## 5. Unverified claims
- UMP IAP prices, current functioning, and LBW support (store page 404; snippets only).
- HowzApp seller identity and country; release date.
- Fulltrack Android availability; DRS price; the 85% accuracy figure (one source); ECN partnership details; founders' titles (sources conflict).
- Khel.ai and V6 deployment counts and certification (press releases).
- PitchVision current pricing and whether the umpire feature is still sold; Digit price age.
- StanceBeam current availability; Spektacom details.
- Whether the Hawkins sensor ever shipped.
- Existence of a no-ball/run-out phone app: none confirmed.

## 6. Sources
- https://apps.apple.com/af/app/ump/id1459216013
- https://apps.apple.com/au/app/ump/id1459216013
- https://apps.appfollow.io/ios/ump/1459216013?country=au
- https://iphoneaddict.fr/apps/sports/ump.html
- https://apps.apple.com/us/app/fulltrack-ai/id1568524044
- https://www.theaustraliatoday.com.au/?p=117605
- https://au.sports.yahoo.com/drs-technology-coming-park-cricket-save-weekend-warriors-lbw-howlers-050122891.html
- https://itwire.com/business-it-news/data/how-s-that-ai-umpiring-in-grassroots-cricket-isn’t-just-about-fairness-—-it’s-a-glimpse-of-sport’s-digital-future.html
- https://www.ecn.cricket/news/full-steam-ahead-for-european-cricket-network-and-fulltrack-ai-the-new-face-of-cricket
- https://researchers.une.edu.au/en/publications/reliability-and-validity-of-fulltrack-ai-app-to-measure-cricket-b/
- https://researchers.une.edu.au/en/publications/a-comparison-of-fulltrack-ai-application-as-an-alternative-to-rad/
- https://apps.apple.com/bb/app/howzapp/id6761311763
- https://www.outlookbusiness.com/spotlight/pr-wire/a-silent-revolution-in-cricket-khelai-takes-drs-to-the-cloud-breaking-a-25-year-old-technology-model
- https://sportsdigest.in/?p=229220
- https://www.tribuneindia.com/news/business/v6-sports-launches-world-class-certified-drs-system-built-in-india-designed-for-global-cricket
- https://www.cricket.com.au/news/3241034
- https://skysports.com/cricket/news/12123/10260741/hawkeye-inventor-trials-new-app
- https://dawn.com/news/amp/1253508
- https://www.thecricketpaper.com/?p=1540
- https://www.espncricinfo.com/story/hawk-eye-app-to-end-club-disputes-1004919 (403, not read)
- https://www.pitchvision.com/products
- https://www.pitchvision.com/pitchvision-becomes-umpire-in-the-nets
- https://www.digit.in/features/general/sports-tech-meet-pitchvision-your-techie-cricket-coach-29540.html
- https://apps.apple.com/app/id1502154672 (Ludimos)
- https://apps.apple.com/us/app/id1532409312 (SPEEDUP Cricket)
- https://apps.apple.com/us/app/-/id6744972352 (CricVision)
- https://apps.apple.com/au/app/stancebeam/id1435907313
- https://yourstory.com/2019/01/cricket-iot-sports-tech-stancebeam
- https://www.kookaburrasport.com.au/cricket/accessories/training-aids/stancebeam
- https://apps.apple.com/us/app/cricheroes-cricket-scoring-app/id1222844050
- https://blog.cricheroes.com/ai-powered-past-match-insights.md
- https://apps.apple.com/app/id1501760643 (One Third Umpire)
- https://apps.apple.com/us/app/-/id1459498778 (Cricket LBW - Umpire's Call)
- https://github.com/kafle1/drs
- https://iitmcvg.github.io/ongoing-projects/Low_Cost_Hawkeye
- https://scholarworks.gsu.edu/entities/publication/1b5e09e6-4752-4b75-aa86-5af9dd24b91f
- https://propakistani.pk/2019/04/02/pakistani-startup-develops-wickets-that-can-detect-no-balls-in-cricket/ (403, not read; title only)
