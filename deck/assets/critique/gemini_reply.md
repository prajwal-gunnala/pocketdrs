1. Best Slide Order & One-Line Headlines (9 Slides)

Title / Hook: One phone on a tripod turns backyard cricket and pickup basketball into instant AI decision review.

The Problem: Street and amateur matches lack cameras, referees, and fair calls—while pro systems cost thousands.

The Solution (PocketDRS): An offline, on-device AI umpire running on a single smartphone with zero cloud latency.

How It Works (The Pipeline): Three steps—Map, Track, Call—turn a high-FPS clip into a confident verdict and slow-mo replay.

Cricket & Basketball Use Cases: Instant front-foot no-ball and run-out checks in cricket, plus make/miss detection and shot charts in basketball.

On-Device Architecture & Speed: Lightweight vision models run locally on mobile GPUs/NPUs so matches stay fast with zero signal.

Competitive Landscape: Unlike multi-camera rigs or cloud-bound tools, PocketDRS needs one phone, works offline, and covers multiple sports.

Live Demo & Validation: Real court/crease clips show frame-accurate calls, confidence scores, and edge-case limits.

Impact, Roadmap & Ask: Built to scale from weekend tournaments to grassroots leagues—here is what we built and what we need next.

2. Light Colour Palette & Font Pairing
Colour Palette (High-Contrast Daylight Sport)

Canvas Background: #F8FAFC (Crisp off-white)

Surface / Cards: #FFFFFF with #E2E8F0 hairline borders

Primary Ink: #0F172A (Deep slate-charcoal for effortless reading)

Secondary Ink: #475569 (Muted slate for captions and labels)

Primary Brand Accent: #0D9488 (Stadium teal—fresh, high-contrast on light surfaces, distinct from generic blue)

Secondary / Alert Accent: #EA580C (Court orange—for callouts, shot markers, and key highlights)

Font Pairing

Headlines & Numbers: Plus Jakarta Sans (Bold/ExtraBold) or Space Grotesk (Bold)—punchy, modern, and sharp for scoreboards and big metrics.

Body & Labels: Inter (Regular/Medium/SemiBold)—clean legibility at large sizes across tight hackathon judge rooms.

3. Slide-by-Slide Visuals & What to Cut

Slide 1 (Title / Hook)

Visual: Full-bleed or right-split real photo of a smartphone mounted on a mini tripod filming an outdoor cricket pitch or basketball hoop at golden hour, with a clean PocketDRS title badge.

Cut: Dark navy background, neon glow effects, and cluttered taglines.

Slide 2 (The Problem)

Visual: Side-by-side real photos of a disputed close play/street match vs. a stadium broadcast camera array; paired with a horizontal bar chart comparing setup complexity/cost tier (Street Match: 0 Cams, PocketDRS: 1 Phone, Pro Broadcast: 6–10 Cams).

Cut: Dense text paragraphs explaining every rule dispute in amateur sport.

Slide 3 (The Solution)

Visual: Clean annotated UI mockup diagram of the phone screen showing live camera view, a verdict pill (NO BALL · 97% CONF), and a 0.25x Replay scrub bar.

Cut: Tiny SVG stick/line drawings and multi-bullet feature lists.

Slide 4 (How It Works — Pipeline)

Visual: Horizontal 3-stage process flow diagram with crisp rounded cards and directional arrows:

Stage 1: MAP → Tap Crease / Court Lines → Homography Matrix

Stage 2: TRACK → High-FPS Buffer → Ball + Pose Detection

Stage 3: CALL → Verdict + Confidence % → Slow-Mo Replay

Cut: Low-level code snippets or over-explained math formulas.

Slide 5 (Cricket & Basketball Use Cases)

Visual: Two-column visual showcase: left has a real cricket crease photo + top-down pitch crease diagram (Popping Crease, Foot Landing Point, No-Ball Line); right has a real hoop/court photo + basketball court shot-chart diagram (Made Shot · Teal Dot, Missed Shot · Orange X, Court Zone %).

Cut: Generic stat cards with vanity numbers.

Slide 6 (On-Device Architecture & Speed)

Visual: Left-to-right system block diagram inside the phone boundary: Camera Frame (60/120 FPS) → Preprocess & Crop → Pose + Ball Models (On-Device) → Rule Engine & Replay UI, with a clear 100% Offline · Zero Cloud Roundtrip badge.

Cut: Tiny architecture sub-labels and speculative future cloud microservices.

Slide 7 (Competitive Landscape)

Visual: Clean 2x2 matrix diagram (X-axis: Setup Simplicity [Multi-Camera / Cloud → Single Phone / Offline], Y-axis: Multi-Sport & Multi-Call Scope [Narrow → Broad]) plotting PocketDRS, Fulltrack AI (1 phone, LBW only, server), Khel.ai (installed cameras, cloud), and Hawk-Eye (6–10 pro cameras)—backed by a compact 4-row comparison table.

Cut: Overcrowded 10-column feature matrices with tiny checkmarks.

Slide 8 (Live Demo & Validation)

Visual: Filmstrip / keyframe sequence diagram (Frame t-4: Release → Frame t: Foot/Rim Contact → Frame t+2: Verdict + Confidence Score) using real test photos/frames, plus a concise accuracy & latency callout strip.

Cut: Walls of benchmark tables or apologies for edge cases.

Slide 9 (Impact, Roadmap & Ask)

Visual: 3-milestone timeline diagram (Hackathon MVP: Offline Cricket + Hoop Calls → Pilot: Local Academies & Tournaments → Next: More Angles & League Tools) paired with one clear judge ask.

Cut: Generic "Thank You / Q&A" filler slide.

4. Top 3 Weaknesses Judges Will Spot in Your Current Deck

Unreadable Hierarchy in Live Judging: Small text, neon accents on dark navy, and dense tables force judges to squint from across a room instead of grasping the core insight in 3 seconds.

Unproven "On-Device" Claim Without Proof: Saying "all offline on the phone" with simple SVG drawings won't convince technical judges—they will immediately ask about frame rate, model size, lighting/occlusion failures, and how homography calibration handles a bumped tripod.

Differentiation Buried in a Table: Putting Hawk-Eye, Khel.ai, and Fulltrack AI in a plain table makes Fulltrack AI's server-bound, LBW-only limitation look like a minor row rather than the exact opening PocketDRS exploits (single phone, offline, multi-call cricket + basketball).

5. Typography Sizes for a 1600×900 Slide

Slide Title / Headline: 44px–52px (Bold, 1 line)

Section / Card Headers: 24px–28px (SemiBold/Bold)

Body Copy & Table Cells: 20px–24px (Regular/Medium — never drop below 20px for core text)

Big Numbers / Key Metrics: 56px–72px (Bold/ExtraBold tabular figures)

Diagram Labels & Badges: 18px–20px (Medium/SemiBold)

Footnotes / Source Captions: 14px–16px (Regular, muted slate #475569)

Want to tailor the demo and architecture slides around a specific phone model or FPS target you tested?