# DSS — DRS for Street Sports

**The phones players already carry become the umpires, the net and lines, the review system and the broadcast crew for any street game.**

Several phones are placed around a game. Each takes one role (live caller, 240 fps recorder, hub, or "equipment" such as the net or a line), and they connect offline. Together they make **instant calls** (a whistle and voice call on every phone) and run **reviews** (multi-angle slow-mo with a confidence band, "umpire's call" and UNSURE), and add spoken commentary, a scoreboard and highlights.

- 🏏 **Cricket:** wides, bowled, no-balls (front foot and waist-high), run-outs, stumpings, edges, boundaries, catches, LBW as a review, street rule packs
- 🏐 **Volleyball:** invisible net (no physical net needed), net-touch sensing with a real net, virtual lines, touch count, rotation and score
- 🏀 **Basketball (half-court / 3x3):** make/miss, 2 vs 3 on a virtual arc, clear-the-ball, shot and game clocks, out of bounds; last touch, travelling and fouls as reviews
- 🎙️ **Broadcast:** spoken calls, offline commentary in Indian languages, scoreboard, TV, highlights
- 🏋️ **Practice mode:** drills tied to calls from your real matches

> **Status:** pitch stage for the **iQOO Builders Cup 2026** (Open Innovation). **No prototype has been built yet.** The product and architecture docs describe design intent; every figure in them is sourced from `research/`.
>
> This repo started as **PocketDRS** (one phone, cricket + basketball). How the idea changed: [`docs/01-ideation.md`](docs/01-ideation.md) §6.

## Contents

| Path | What |
|---|---|
| [`docs/01-ideation.md`](docs/01-ideation.md) | How the idea evolved: MotionIQ → PocketDRS → DSS, with the evidence behind each decision |
| [`docs/02-product.md`](docs/02-product.md) | DSS problem, users, roles, calls per sport, broadcast, practice, competition, business |
| [`docs/03-architecture.md`](docs/03-architecture.md) | Role-based multi-phone design, components, decision logic, risks |
| [`research/00-validation-notes.md`](research/00-validation-notes.md) | Research index, what was verified, corrections, open gaps |
| [`research/01`–`04`](research/) | Round 1: cricket competitors, basketball/multi-sport competitors, technical feasibility, market data |
| [`research/05`–`10`](research/) | Round 2: cricket officiating, volleyball, basketball, multi-phone system, broadcast experience, training and market |
| [`deck/DSS_Pitch_Deck.pdf`](deck/DSS_Pitch_Deck.pdf) | 11-slide DSS pitch deck (HTML source in `deck/src/pitch.html`) |
| [`docs/pdf/`](docs/pdf/) | PDF exports of every doc and research file, plus the combined **DSS_Documentation.pdf** (`node docs/build/build.mjs`, after `npm ci` in `docs/build`) |
| [`context/`](context/) | Original MotionIQ concept and earlier decks |

## Rebuild the deck

```bash
./deck/build.sh   # needs google-chrome
```

## Principles

1. **Explainable** — show the decisive frames, the track and the line.
2. **Honest** — show a confidence band; say **UNSURE** when the cameras can't see.
3. **On-device** — video never leaves the phones; works offline.
4. **Assist on hard calls** — review calls give evidence; the players make the final call.
