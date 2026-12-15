# 01 · Ideation — from MotionIQ to PocketDRS to DSS

> Status: pitch stage (iQOO Builders Cup 2026 submission). No prototype built yet.

## 1. Where it started: MotionIQ

The first concept was **MotionIQ — an AI physical-intelligence platform** (see `context/MotionIQ_Product_Concept.pdf`). One phone would observe, understand, coach and improve human movement:

| Idea in MotionIQ | What it meant |
|---|---|
| AI form coach | Pose tracking → detect one form issue → speak one cue → verify the next rep |
| TV motion games | Phone on the TV, body as controller, cardio games |
| AI umpire | Phone-based officiating for cricket / badminton / tennis |
| Wellness / nutrition ("Fuel") | BMI + calories burned → food targets |
| Multi-phone tracking | Several phones fused into a 3D view of an area |

Two MotionIQ decks were produced along the way and are kept in `context/archive/` for reference.

## 2. Why we narrowed it

Feedback and our own review showed MotionIQ was **too broad for a 30-hour build** and for a clear pitch:

- Fitness/form coaching and diet apps are crowded; judges would see little novelty.
- Four products in one pitch dilutes the story; nothing would be demoed deeply.
- The most distinctive, India-relevant and demo-friendly piece was the **AI umpire**.

**Decision:** focus on the AI umpire. Fitness, cardio games and nutrition are dropped from the pitch (they may return later as a separate product built on the same vision engine).

## 3. Team brainstorm — what we discussed and decided

Summary of the team chat that shaped the product:

**Approach**
- First **map the area** (crease / court lines), then **track the ball**.
- With one phone there will be **hidden points** (occlusion); **two phones** can cover each other.

**Sports we considered**

| Sport | Discussion | Decision |
|---|---|---|
| Cricket | Ball is small and fast; tracking the whole pitch is very hard on a phone. Near the wickets the ball and players are close to the camera, so it's easier. | ✅ **Build** — calls around the stumps/crease |
| Basketball | Ball is big, doesn't fly out of frame (unlike volleyball), hoop is fixed; fouls can also be tracked. | ✅ **Build** — make/miss, travelling, double dribble |
| Badminton | "Invisible net" idea is attractive, but the shuttle is very hard to track. | 🟣 Pitch only (roadmap) |
| Volleyball | Invisible net possible, but the ball goes very high and leaves the frame. | 🟣 Pitch only (roadmap) |
| Hockey, table tennis | Small/fast objects — phone camera hardware limits. | ❌ Not claimed |
| Kho-kho, kabaddi | Good Indian angle; fit better as cardio games than as officiating. | 🟣 Mentioned as future line calls / games |

**Ideas parked**
- *Imaginary basket* (shoot at a virtual hoop when there's no court) — fun, but a cardio-game feature, not officiating. Parked with the fitness ideas.
- An idea that automated too much of the game was dropped because it "kills the joy of the sport" — **PocketDRS assists the human umpire; it doesn't replace play.**

**Hardware reality check (agreed)**
- Tracking tiny objects (shuttle, table-tennis ball, a full cricket delivery) is a **hardware limit** of phone cameras today. We don't claim it.
- Decide on **2 sports for the build**, pitch the others.

## 4. Naming

We wanted the name to say "DRS" so any cricket fan instantly understands it.

**PocketDRS — Pocket Decision Review System.**
- "DRS" = Decision Review System, the review technology used in professional cricket.
- "Pocket" = it runs on the phone already in your pocket, no extra hardware.
- Alternatives considered: *GullyDRS*, *DRS Lite*. A search found no existing product named PocketDRS (Dec 2026), but a trademark check is still needed before launch.

## 5. Principles we keep from MotionIQ

1. **Explainable** — show the decisive frame and the line, not just a verdict.
2. **Honest** — return **UNSURE** when visibility or confidence is low.
3. **On-device** — video never leaves the phone; works offline.
4. **Assist, don't replace** — the human umpire makes the final call.
5. **Narrow MVP, big roadmap** — demo two sports well; pitch the rest.

## 6. From PocketDRS to DSS (Dec 15, 2026)

A second round of team discussion and research (`research/05`–`10`) changed the product. This section records the decisions and the evidence each one rests on. Decisions are the team's; evidence is cited.

| Decision | PocketDRS | DSS | Evidence / reason |
|---|---|---|---|
| Name | PocketDRS | **DSS — DRS for Street Sports** | Team decision. "DRS" kept so cricket fans understand it at once. |
| Phones | One phone; second optional | **Several phones, each with a role** (caller, recorder, hub, equipment) | Android high-speed sessions give no live frames and force auto-exposure, so one phone can't make live calls and record 240 fps [F] — `08-multi-phone-system.md` |
| Kinds of calls | One verdict per appeal | **Instant calls** (objective geometry, whistle on every phone) and **review calls** (slow-mo, confidence band, umpire's call, UNSURE) | Pros automate only objective calls and keep others for human review [F] — `05-`, `06-`, `07-` |
| Sports in the build | Cricket + basketball | **Cricket + volleyball + basketball** | Team decision. Volleyball added for the invisible net; basketball kept for scoring and clocks |
| Cricket scope | No-ball + run-out (stumping stretch, LBW roadmap) | Full umpiring team incl. edges, boundaries, waist-high no-ball, **LBW as a review** | LBW kept as review only: no published phone LBW accuracy, and pros don't overturn far-from-stumps LBWs [F] — `05-`. Most gully games drop LBW [F], so it is a switchable rule |
| Volleyball | Roadmap ("ball leaves the frame") | **Built**: invisible net, real-net touch sensing, virtual lines | Several phones cover the frame problem; horizon geometry and phone tilt error support the net [F] — `06-` |
| Basketball scope | Make/miss, travelling beta | Make/miss, 2 vs 3, clear-the-ball, clocks, out of bounds as instant; last touch, travelling, fouls as review | NBA uses a sensor ball for touches; FIBA bars travel challenges [F] — `07-` |
| Broadcast layer | Not in scope | Spoken calls, offline commentary in Indian languages, scoreboard, TV, highlights | No offline Indian-language commentary for local matches found [F] — `09-` |
| Practice / training | Dropped | **Practice mode tied to match calls** + sport-based motion games | Generic camera games already exist in India (RallyCade 100K+, Shadow Cricket) [F/S], so only drills tied to officiated data are pitched as different — `10-` |
| Principles | Explainable, UNSURE, on-device, assist, narrow MVP (two sports) | Principles 1–4 **kept**; principle 5 replaced: three sports in the build | Team decision |

### Novelty wording after research
- Use: "first phone-only invisible net for volleyball we found"; "no consumer product found that fuses a few user-owned phones into one decision for grassroots sport".
- Don't use: "first virtual net" (US7771295, 2008, lapsed; Goodminton) or "first multi-phone officiating" (Genius Sports Dragon, 28+ iPhones per Premier League stadium) [F] — `06-`, `10-`.
