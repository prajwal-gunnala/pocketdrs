# PocketDRS — Pocket Decision Review System

**An AI umpire for every gully, turf and court — on one phone.**

PocketDRS turns a phone on a tripod into a decision-review system for grassroots sport. It maps the crease or court, tracks the ball and players from a high-frame-rate clip, and returns a verdict with a confidence score and slow-motion replay — all on-device.

- 🏏 **Cricket:** front-foot no-ball, run-out (stumping stretch; LBW on the roadmap with 2 phones)
- 🏀 **Basketball:** make/miss + shot chart (travelling in beta, double dribble on the roadmap)
- 🟣 **Roadmap:** invisible net for badminton & volleyball, kabaddi/kho-kho line calls, multi-phone 3D

> **Status:** pitch stage for the **iQOO Builders Cup 2026**. No prototype has been built yet — this repo holds the pitch deck, product/architecture docs and research.

## Contents

| Path | What |
|---|---|
| [`deck/PocketDRS_Pitch_Deck.pdf`](deck/PocketDRS_Pitch_Deck.pdf) | 9-slide pitch deck (PDF, light theme) |
| [`deck/src/pitch.html`](deck/src/pitch.html) | Deck source (HTML/CSS) — edit and rebuild |
| [`deck/build.sh`](deck/build.sh) | Renders the PDF with headless Chrome |
| [`deck/assets/`](deck/assets/) | Photos (AI-generated with Gemini, visible watermark kept), image prompts, heading font (Plus Jakarta Sans, OFL), design critique |
| [`docs/pdf/`](docs/pdf/) | All docs as styled PDFs, incl. the combined **PocketDRS_Documentation.pdf** |
| [`docs/build/`](docs/build/) | `node docs/build/build.mjs` renders the docs to PDF (run `npm ci` there first) |
| [`docs/01-ideation.md`](docs/01-ideation.md) | How the idea evolved, team decisions, naming |
| [`docs/02-product.md`](docs/02-product.md) | Problem, users, features, scope, business model |
| [`docs/03-architecture.md`](docs/03-architecture.md) | System design, decision logic, stack, risks |
| [`research/00-validation-notes.md`](research/00-validation-notes.md) | Research index + which claims were independently verified |
| [`research/`](research/) | 4 reports: cricket competitors, basketball/multi-sport competitors, technical feasibility, market data |
| [`context/`](context/) | Original MotionIQ concept and earlier deck versions |

## Rebuild the deck

```bash
./deck/build.sh   # needs google-chrome
```

## Principles

1. **Explainable** — show the decisive frame and the line.
2. **Honest** — say **UNSURE** when the camera can't see.
3. **On-device** — video never leaves the phone.
4. **Assist, don't replace** — the human umpire makes the final call.
