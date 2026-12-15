# 04 - Broadcast experience layer: commentary, calls, voice review, scoreboards, highlights, casting and streaming

Research date: 2026-12-15. Scope: the "broadcast experience" of DSS (DRS for Street Sports). This covers AI commentary, spoken calls, the voice "review" command, live scoreboards and clocks, automatic highlights, stats, TV output and streaming. The target is on-device, offline use in Indian languages.

Tags: **[F]** the page was fetched and the figure read from it. **[S]** the figure comes from a search-result snippet or summary only. **[SELF]** the figure is a company or vendor claim (combined with F or S). "Not found" means I searched and found nothing. Casting figures in `pocketdrs/research/03-technical-feasibility.md` are not repeated here. Only new findings are added.

---

## Summary

- **Commentary is shipping in India, but it is cloud-based and mostly translation or dubbing, not generation from events.**
  - FanCode with CAMB.AI ran Hindi commentary that was "completely AI-driven" for CPL 2025 [F, SELF]. The method (translation or generation) and the latency are not disclosed.
  - JioStar's IPL 2026 regional push used 160+ human voices across 12 languages, with no AI commentary in the cited report [F]. AI live translation with NVIDIA is "being studied" [S].
  - CricHeroes added "richer, contextual AI commentary" in v26.9 (Sep 2026). It appears to be text, not audio [F].
  - Stumps (a small app) lists "automated voice commentary" in English only [F].
  - **No product was found that gives spoken, offline, Indian-language commentary for local matches.** This is an open gap.
- **Templated text plus TTS is the safer core; an LLM can add colour.**
  - LLMs hallucinate on sports play-by-play even at 70B scale: 3,312 errors were annotated across 180 NBA summaries [F].
  - Structured JSON input cuts errors by 65-69% [F].
  - WSC Sports still needs chain-of-thought verification guardrails [F].
  - DSS knows the event (OUT, WIDE, NET) exactly, so a template gives zero factual risk and zero latency.
- **On-device LLMs are fast enough on flagships for one-line colour.**
  - Gemma-4-E2B on a Galaxy S26 Ultra GPU: 52 tok/s decode, 0.3 s time to first token, 676 MB peak CPU memory [F, SELF].
  - Llama 3.2 1B (SpinQuant) on a OnePlus 12: 50 tok/s decode, 0.3 s TTFT, about 1.9 GB RSS [F].
  - Llama 3.2 3B: 19.7 tok/s [F].
  - A 20-token line therefore takes about 0.7-1 s. The bottleneck is Indic-language quality of small models, which I found no measurements for.
- **Indian-language TTS: offline options exist, but expressive offline Indic voices are weak.**
  - ML Kit GenAI TTS (alpha) supports only hi-IN among Indian languages. It runs only on Pixel 8+ and Galaxy S25+, with about 100 ms to first audio [F, SELF].
  - AI4Bharat VITS-Rasa-13 is exported to sherpa-onnx: 13 languages, 1,024 speakers, 32 emotions, about 150 MB, CC-BY-4.0 [F].
  - Indic Parler-TTS: 0.9B parameters, Apache-2.0, gated, too heavy for real-time on a phone (inference).
  - Sarvam Bulbul is cloud only: under 250 ms time to first audio, ₹20-30 per 10k characters [F, SELF].
  - Pre-recorded human clips for the fixed calls ("Out!", "Wide!", "Net!") are the obvious answer (inference).
- **Voice "review" in a crowd is the riskiest item.**
  - KWS accuracy collapses at low SNR. One small model scored about 26% on babble noise at -10 dB [S].
  - Picovoice's benchmark uses 10 dB SNR only [F].
  - Porcupine reportedly supports Hindi custom wake words [S].
  - No Indian-English or Hindi KWS benchmark in crowd noise was found.
  - A physical button, a gesture or a deliberate two-word phrase is the fallback.
- **Highlights: CricHeroes already sells AI highlights, but only for streamed tournaments of 12+ matches, in select cities, at ₹29 per player and ₹49 per match [F, SELF].**
  - Phone (mobile) streams are not eligible [F].
  - A DSS phone that already has event timestamps (wicket, boundary) can cut highlights locally at almost no cost. This is a clear differentiator.
- **Streaming demand is real but evidenced mainly by supply-side claims.**
  - SportVot: about 100K matches streamed in FY26, about ₹19 Cr revenue [F, SELF].
  - CricHeroes sells per-match streams at $2.49-$4.99 [F].
  - No independent viewership figures for local streams were found.
- **TV output.**
  - Pixel 8/8a/8 Pro gained USB-C DisplayPort output in June 2024 [S].
  - No measured latency for phone HDMI output was found.
  - Casting figures (Chromecast about 100-650 ms) are blog or vendor numbers [S].
  - For a scoreboard, a latency of 0.1-1 s is acceptable. Replays matter more.

---

## 1. Automated sports commentary

### 1.1 Research
- **Survey.** "AI-Generated Game Commentary" (arXiv 2506.17294; v2 published at IJCAI-26) reviews 45 commentary datasets and methods [S]. Its taxonomy is Live Observation, Strategic Analysis and Historical Recall, with Descriptive, Analytical and Background commentary types [S]. It lists generation speed and real-time reasoning as open challenges [S].
- **Latency engineering.** arXiv 2606.13322 runs LLM text generation in parallel with speech playback and buffers candidate utterances. This cut mean silence between utterances from **9.6 s to 0.3 s** [F] (abstract only; model and hardware not stated).
- **Soccer.**
  - SoccerNet-Caption (CVPRW 2023) has **36,894 timestamped commentaries over 715.9 h from 471 games** [S].
  - Its task pairs action spotting (the timestamp) with captioning. SoccerNet 2024 scored captions within a 30 s window using METEOR [S].
  - The "GOAL" dataset named in the brief was not found in my searches.
  - Live Football Commentary (INLG 2025) is Japanese football with tracking data [S].
- **Cricket.**
  - CMT-Bench (arXiv 2510.18173) uses Cricinfo ball-by-ball commentary, but for text-to-table, the reverse direction [S]. It covers 498 ODI innings and 116 IPL 2025 innings, with 6,500+ samples [S].
  - Hegde et al. (Springer 2022) select from predefined templates using ball outcome and run rate [S]. This is essentially the templated approach.
  - One encoder-decoder LSTM paper built a video-commentary pair dataset because none existed [S].
  - A Hugging Face "Cricket-Commentary" dataset exists (VinitT) [S], not inspected.
  - **No Hindi or code-mixed cricket commentary dataset was found** [S, search returned only general Hinglish corpora].
- **Hallucination evidence.**
  - Input Matters (arXiv 2510.21034, INLG 2025) tested Llama-3.1-70B and Qwen2.5-72B on 180 NBA game summaries and found **3,312 factual errors** [F].
  - JSON input cuts error rates by **69% (Llama) and 65% (Qwen)** compared with unstructured input [F].
  - The most common error is event substitution, such as calling a layup a free throw [S].

### 1.2 Products
| Product | What | Live? | Language | Where it runs | Source tag |
|---|---|---|---|---|---|
| IBM watsonx at Wimbledon / Masters (2023) | Generated narration and captions on **highlight clips** | No (highlights only) | English | Cloud | [F] (Wimbledon release); Masters 20,000+ clips [S] |
| IBM at Wimbledon 2025 | "Match Chat" agent and "Catch Me Up" (Granite) | Q&A, not commentary | English | Cloud | [S] |
| WSC Sports (NBA app etc.) | LLM-scripted recap narration ("Roger" for script, "John" for TTS) | Near-live: recap in **1-2 min, down from 3-4 h** | EN, plus ES/FR/PT and others | Cloud | [F, SELF] |
| Fox Sports | Colin Cowherd AI agent (ElevenLabs clone) for Q&A | Not commentary | English | Cloud | [S] |
| FanCode x CAMB.AI (Sep 2025) | Live AI commentary; Hindi for **CPL 2025 "completely AI-driven"**; male and female voices | Yes | Hindi + "multiple Indian languages" | Cloud | [F, SELF]; latency not stated |
| ElevenLabs x Star Sports (Feb 2025) | Localising pre- and post-match player audio EN to Hindi/Tamil; live near-real-time translation is a goal | Not yet live | Hindi, Tamil | Cloud | [F, SELF] |
| JioStar IPL 2026 | 12 languages, 160+ commentators, human-led; regional watch time up 33% year on year | Human | 12 languages | n/a | [F] (Deccan Chronicle) |
| JioStar x NVIDIA | "Studying" live AI translation of commentary into dialects | Study | Indian dialects | Cloud | [S] |
| JioStar | ChatGPT-based multilingual live Q&A in IPL 2026 | Q&A | Multilingual | Cloud | [S] |
| CricHeroes v26.9 (Sep 2026) | "AI commentary, now more alive: richer, more contextual" | Text, ball by ball | Not stated | Cloud (inferred) | [F] (App Store notes) |
| Stumps - The Cricket Scorer | "Automated voice commentary"; free; 26 ratings | Yes | English only listed | Not stated | [F] |
| CricDost | "Auto-generated ball by ball commentary" | Text | Not stated | n/a | [S] |
| AIKash (PlayVerse, Bengaluru) | "India's first AI cricket commentator", Hinglish, neural TTS trained on "10,000 h" | Claimed live | Hinglish | Not stated | [F] from a Substack post only; **low reliability, unverified** |
| Google Gemini API competition "AI Cricket Commentator" | Per-ball multilingual commentary with optional TTS | Demo | Multilingual | Cloud (Gemini) | [S] (page now redirects) |

**Takeaway.** Nothing combines (a) local-match events, (b) spoken output, (c) Indian languages and (d) offline use.

### 1.3 Latency
- Watsonx and WSC work after the event, on clips: seconds to minutes.
- For DSS, a decision should be spoken within about 1 s of the call. Templated TTS meets that easily. An LLM line would sit in a parallel "colour" channel (see the 9.6 s to 0.3 s result above).

## 2. On-device LLMs on Android flagships

| Model | Device / SoC | Engine / backend | Prefill tok/s | Decode tok/s | TTFT | Memory | Tag |
|---|---|---|---|---|---|---|---|
| Gemma-4-E2B (2.58 GB) | Galaxy S26 Ultra | LiteRT-LM GPU | 3,808 | 52 | 0.3 s | 676 MB peak CPU | [F, SELF] |
| Gemma-4-E2B | Galaxy S26 Ultra | LiteRT-LM CPU | 557 | 47 | 1.8 s | 1,733 MB | [F, SELF] |
| Gemma-3n-E2B | Galaxy S24 Ultra | LiteRT-LM | 111 / 816 (columns unclear) | 16 (unclear) | - | - | [S] |
| Llama 3.2 1B SpinQuant | OnePlus 12 | ExecuTorch (XNNPACK + KleidiAI) | 260.5 | 50.2 | 0.3 s | 1,921 MiB RSS; 1,083 MiB file | [F] |
| Llama 3.2 1B BF16 | OnePlus 12 | ExecuTorch | 60.3 | 19.2 | 1.0 s | 3,185 MiB RSS | [F] |
| Llama 3.2 3B SpinQuant | OnePlus 12 | ExecuTorch | 89.7 | 19.7 | 0.7 s | 3,726 MiB RSS | [F] |
| Llama 3.2 3B BF16 | OnePlus 12 | ExecuTorch | 21.2 | 7.6 | 3.0 s | 7,419 MiB RSS | [F] |
| Qwen3-1.7B Q8_0 | S24 Ultra (SD 8 Gen 3) | llama.cpp OpenCL | - | 16.6 | - | 1.8 GB file | [F] (single dev blog) |
| Phi-4-mini 3.8B Q8_0 / Q4_0 | S24 Ultra | llama.cpp OpenCL | - | 9.0 / 5.1 | - | 3.8 / 2.3 GB file | [F] (single dev blog) |
| FastVLM-0.5B | SD 8 Elite Gen 5 NPU | LiteRT | >11,000 | >100 | 0.12 s | - | [F, SELF] |
| Granite (small) | S25 Ultra (8 Elite) | NexaSDK NPU vs CPU | - | ~92 vs 40 | - | - | [S, SELF] |

- **Gemini Nano (ML Kit Prompt API).** It reached alpha in Oct 2025 and works best on Pixel 10 (nano-v3) [S]. Device lists vary between Pixel 9/10, Galaxy S26, vivo X200/X300 and others [S]. Inference is allowed only when the app is in the foreground [S]. That suits a match-day app.
- **Indic quality of small LLMs.**
  - Sarvam-1 (2B) has a tokenizer fertility of 1.4-2.1 on Indic text and claims 4-6x faster inference than larger models [S, SELF].
  - **No phone benchmark of Hindi or Tamil generation quality was found.**
- **Templated vs LLM (recommendation, inference).**
  - DSS events are discrete and certain (OUT, WIDE, NET, POINT, SCORE). Template banks with variety (5-20 variants per event, with context slots for score, over and player) give zero hallucination, under 50 ms of text and offline Indic support through human-written templates.
  - Use an LLM only for optional "colour" (a milestone or a match situation), fed strict JSON. Discard any line that fails a template-derived fact check, as WSC's guardrail does [F].

## 3. Indian-language TTS

| Option | On-device? | Indian languages | Latency | Expressive? | Licence / cost | Tag |
|---|---|---|---|---|---|---|
| Android platform TextToSpeech (Google "Speech Recognition & Synthesis") | Yes (downloadable voices) | Hindi, Bengali, Kannada, Tamil, Telugu and others listed; **official offline list not found** | Not measured; one blog says engine binding adds hundreds of ms on low-end phones; reusing one instance saves >80 ms | Neutral | Free | [S] |
| ML Kit GenAI TTS (alpha, 1.0.0-alpha2) | Yes (voices downloaded; through AICore) | **hi-IN only** among Indian languages; 21 locales | "~100 ms" to first audio; up to 50x real time | "8 expressive voices" | Free; Pixel 8-11, Galaxy S25/S26, Z Fold8/Flip8 only | [F, SELF] |
| AI4Bharat VITS-Rasa-13 (sherpa-onnx export) | Yes (ONNX) | 13 Indic languages | RTF not published | **32 emotion IDs**, 1,024 speakers | CC-BY-4.0 weights; ~150 MB fp32 | [F] |
| AI4Bharat Indic Parler-TTS | Technically local; 0.9B F32 | 21 (20 Indic + EN); 69 voices | Not published | Emotion prompts (Happy, Surprise, Anger...; no "excited") officially in 10 languages incl. Tamil, Kannada, Marathi, Bengali | Apache-2.0, gated | [F] |
| AI4Bharat IndicF5 | Local GPU-class | 11 languages; 1,417 h of training data; voice cloning | n/a | Via reference audio | Commercial use reportedly restricted | [S] |
| Svara-TTS (Kenpath, Oct 2025) | Local, Orpheus-based (LLM-sized) | Multiple Indic | n/a | Happy and sad styles demoed | Dataset licences apply | [S] |
| Sarvam Bulbul v3 / v4 Flash | **Cloud only** (API; v3 also on AWS SageMaker) | 11 (10 Indic + Indian English) | <250 ms time to first audio [SELF] | Context-driven emotion; 83 voices / 224 styles (v4) | ₹30 (v3), ₹20 (v4 Flash) per 10k characters | [F, SELF] (v4 blog), [S] (v3) |
| ElevenLabs v3 | Cloud | Hindi among 70+ | n/a | `[excited]` audio tags; "enthusiastic sports commentary" demo | Paid | [S] |
| CAMB.AI | Cloud | Hindi + others | n/a | "Prosody and excitement" claim | B2B | [F, SELF] |
| Picovoice Orca | On-device | Not checked for Indic | 130 ms first word | n/a | Commercial | [S, SELF] |
| Kokoro-82M / Piper via sherpa-onnx | Yes | Hindi (Piper Hindi rated "poor" by one project) | MediaPipe streaming | Neutral | Apache / MIT (varies) | [S] |

**Implication (inference).** For the fixed calls, record a human voice pack per language: about 30 clips × N languages, with real excitement and essentially 0 ms of latency. Use on-device TTS only for variable text such as scores and names.

## 4. Voice "review" / keyword spotting in noisy crowds

- **Noise robustness.**
  - KWS accuracy "falls at a steep rate" past an SNR threshold [S].
  - On Babble noise at -10 dB, one small model was about **26%** accurate unadapted, rising to 42-46% with test-time adaptation (AdaKWS) [S].
  - On-device adaptation gave up to **14%** gains at 0 dB using under 10 kB of memory [S].
- **Picovoice Porcupine.**
  - Its benchmark mixes in DEMAND noise at **10 dB SNR** (18 environments) and compares accuracy at 1 false alarm per 10 h [F]. Per-engine numbers were only in figures. A snippet gives Porcupine 97.3%, Snowboy 68.1% and PocketSphinx 48.0% [S, SELF].
  - Hindi is listed among 17 languages for custom wake-word training, including on the Free plan [S]. Hindi was not listed on the SDK page fetched [F], so this needs checking.
- **openWakeWord.**
  - Trained 100% on synthetic TTS speech. It targets **<5% false rejects and <0.5 false accepts per hour** [S].
  - A Silero VAD gate reduces false positives from non-speech noise [S].
  - LiveKit's fork claims 100x fewer false positives [S, SELF].
- **Android on-device ASR.**
  - `createOnDeviceSpeechRecognizer` exists from API 31, with runtime language checks [S].
  - A developer got hi-IN offline recognition working. Android 14 language switching fixed Hinglish errors, such as "dizzy" being heard as "डीसी" [F]. No WER was reported. It crashed on a OnePlus 9R (Android 12) with no on-device recognizer [F].
  - ML Kit GenAI ASR reports 8-9% WER on FLEURS across 100+ languages and about 10x real time [F, SELF].
- **Indian datasets.**
  - Hindi KWS CNN with 40,000 samples (IIT Roorkee, 2026) [S].
  - Indian EmoSpeech Command dataset [S].
  - LDC2022S03: Hindi and Indian-English digits [S].
  - Svarah: 9.6 h of Indian-accented English for ASR [S].
  - **No crowd-noise KWS benchmark for Indian English or Hindi was found.**
- **Implication (inference).**
  - Use a distinctive two-word trigger ("DSS review" or "रिव्यू लो") plus captain-phone proximity and VAD gating.
  - Always keep a tap or hardware-button fallback.
  - Collect real ground audio to measure false accepts per hour.

## 5. Automatic highlights

- **CricHeroes AI Highlights (blog, 7 Oct 2024)** [F, SELF]:
  - The match must be live-streamed with the **Score Ticker plan or a professional camera**. Mobile streaming is not supported.
  - Only tournaments with **≥12 matches**, in select cities in India, the USA/Canada and the UAE.
  - Player highlight ₹29 (the first is free); match highlight ₹49. Delivered after the match.
  - US App Store prices: Player Highlight $3.00 [F]; Match Highlight $5.00 [S].
  - v26.9 adds per-delivery clip sharing (video or GIF) and AI "shot scores" [F].
- **Pixellot.**
  - CricketTV uses up to 3 cameras with automated production [S].
  - Showcased in New Delhi in Nov 2022 [S].
  - Reaches Indian grassroots via SportVot bundles [F].
- **Veo.** Cricket is "Interactive Player only" (no full automated production) [S]. The camera is $1,799 [S] plus a subscription of $80-275/month [S]. Third-party prices conflict.
- **Trace (PlayerFocus, 2023).** Per-player highlight playlists for $15/month per player [S, SELF].
- **SportsVisio.** Volleyball stats and highlights appear in release notes. Processing is cloud upload [S] (see 02-basketball file).
- **Hudl Focus (volleyball).** Not found.
- **Methods.**
  - Audio excitement from commentator pitch and formants plus crowd noise (Bořil et al., Interspeech 2010) [S].
  - Caveat: constant crowd noise makes audio energy unreliable [S].
  - Cricket highlights from replays, audio intensity, celebration and field cues (Shukla, CVPRW 2018) [S].
  - Lightweight audio-plus-video deep model (arXiv 2501.16100) [S].
  - NV Play auto-packages highlights by event type (wickets, boundaries) [S].
- **On-device feasibility (inference).** DSS already timestamps decisions and can take scorer input, so highlights reduce to clip cutting (MediaCodec/FFmpeg remux, no re-encode) around known events. This is cheap and offline, unlike CricHeroes' stream-dependent cloud pipeline. No phone benchmark was fetched.

## 6. Live scoreboards and scoring apps (cricket, volleyball)

- **CricHeroes** (scoring, streaming, highlights; 794 ratings at 4.7 on the US store; v26.12.1, Dec 3) [F]:
  - Streams from a phone, or through OBS/vMix with its **Score Ticker overlay** [S].
  - Purchases: Live Stream 1st Match $2.49; 50-over full match $4.99; Pro $9.99/month or $24.99/year; Pro Infinity $69.99 [F].
  - Publishes monthly "star Score Ticker streamer" rankings; the April 2026 top streamer handled 160 matches [S]. The page could not be fetched (404).
  - No TV-display or casting feature is described [F].
- **Stumps - The Cricket Scorer** (Diyas Coders): free; automated voice commentary; offline scoring; no TV or casting mentioned; 26 ratings [F].
- **Other cricket.** CrickPro Live (iPad stream with ticker), CricksSync (Android, YouTube overlay with "live pass"), Cricketers Pitch (free streaming claim), Khelo by Canopas (open-source cricket scorer) [S].
- **"Kheloo".** Not found. The nearest names are Khelo (Canopas) and Ofside (multi-sport including volleyball) [S].
- **Volleyball.**
  - No India-focused volleyball scorer was found on Google Play.
  - Kali (Karnataka, multi-sport, offline scoring) does not list volleyball [S].
  - Multi-screen or TV output exists in Western iOS apps: Ace Volleyball Scoreboard (HDMI/AirPlay, $2.99), VB Scoreboard Basic (same-WiFi sync), VolleyWatch (live score link) [S].
  - SportVot provides scoring graphics for streamed volleyball [S].
  - TNVL is a spectator app only [S].
- **Combining scoring with camera calls.** No app was found that pairs a scorer with automated camera decisions in cricket or volleyball. CricHeroes' scoring plus streaming plus highlights is the nearest. This matches the competitor findings in `01-cricket-competitors.md`.

## 7. Casting / output to TV

See `03-technical-feasibility.md` for the existing figures: Chromecast about 150-600 ms, Miracast about 20-350 ms, and an Android Police 2014 test. New findings:
- **Pixel 8 / 8 Pro / 8a** got USB-C DisplayPort output (mirroring) in the June 2024 Feature Drop [S]. Android 16 added desktop mode over DP Alt Mode on supported Pixels [S]. DisplayLink docks are not supported for desktop mode [S].
- Android Police 2014 example: about 260 ms, "probably <100 ms" with the router nearby [S]. Airtame quotes about 650 ms for Google Cast to AirServer [S, SELF]. KTC and TechYorker give 70-110 ms without a method [S]; unreliable.
- Google Cast is designed for media, not real-time mirroring. HLS-based casting delay was reported at 6-8 s [S].
- **No measured millisecond latency for phone USB-C to HDMI was found.**
- **Inference.** A scoreboard rendered by a smart-TV browser or Cast receiver app over LAN (state sync, not video mirroring) avoids mirroring latency entirely. Sending a few bytes per update should be well under 1 s, though this was not measured.

## 8. Spectator / streaming demand in India

- **SportVot** (Inc42, 13 May 2026) [F, SELF]:
  - About 100K matches streamed in the last fiscal year; 35+ sports, with kabaddi, football and cricket the top sports in India.
  - FY26 revenue about ₹19 Cr; ₹32.7 Cr raised, about ₹40 Cr in total.
  - Human remote commentators; automatic highlight clips; venue failure rate 5-7%.
  - Earlier claims: 40,000+ matches and 100M+ viewership [S, SELF]; "3.5 lakh matches digitised" (Jul 2025) [S, SELF]. These are inconsistent.
- **CricHeroes.**
  - Sells per-match streams [F]. Its streaming programme supports a community of semi-pro streamers ranked monthly [S].
  - 4.87M matches scored in 2025 (see `04-market-data.md`). The streamed share was not found.
- **FanCode.** Streams 17,000+ matches a year, including 6,000+ cricket matches [F, SELF]. It lists local events such as the Siechem Pondicherry 10-overs tournament [S].
- **ISPL** (pro tennis-ball T10). Broadcast on Star Sports and JioHotstar in 2026 [S]. This shows broadcaster interest in the street-cricket format.
- **Regional demand.** IPL 2026 regional digital watch time rose 33% year on year; Telugu share +30%, Kannada reach +30% [F]. One report says English was <10% of JioStar cricket watch time [S].
- **Not found.** Independent viewership of YouTube local cricket streams, or lakh-view examples.

---

## Feasibility table

| Feature | Offline on-device? | Indian languages | Latency vs need | Evidence strength | Rating |
|---|---|---|---|---|---|
| Spoken calls ("Out!", "Wide!", "Net!") | Yes (pre-recorded clips or TTS) | Any (record voice packs) | ~0-100 ms; need <1 s | Strong (trivial) | **Green** |
| Templated ball-by-ball commentary (text and speech) | Yes | Yes with human-written templates plus on-device TTS (hi-IN good; others via VITS-Rasa, quality unmeasured) | <0.5 s | Medium | **Green/Amber** |
| LLM "colour" commentary | Yes on 2024+ flagships (1-2B at 45-52 tok/s) | Indic quality of small models unmeasured | ~0.7-1.5 s per line | Medium (speed), weak (quality) | **Amber** |
| Expressive or excited Indic TTS offline | Partial (VITS-Rasa emotion IDs; ML Kit hi-IN) | Patchy | OK | Weak | **Amber** |
| Voice "review" KWS in crowd | Yes (Porcupine, openWakeWord) | Hindi custom words reportedly yes; Indian-English untested | <0.5 s | Weak (no crowd or Indian benchmark) | **Amber/Red**; keep a button fallback |
| Live scoreboard and clocks across phones | Yes (local network or BLE sync) | UI strings only | Sub-second (inference) | Medium (many apps do it online) | **Green** |
| TV output | Wired: Pixel 8+ and others; wireless: Cast/Miracast | n/a | 0.1-0.65 s (unmeasured or vendor figures) | Weak/medium | **Amber** (device-dependent) |
| Auto highlights from known events | Yes (clip cut on device) | n/a | Post-over or post-match | Medium (CricHeroes proves demand at ₹29-49) | **Green** |
| Player stats from scorer and calls | Yes | n/a | n/a | Strong (standard scoring) | **Green** |
| Live streaming to YouTube | Needs network | n/a | n/a | Strong demand signals (SportVot, CricHeroes) | **Green**, but not offline |

## Open gaps (not found)
1. Measured latency and quality of FanCode/CAMB.AI Hindi AI commentary; whether it is translation or generation.
2. Any phone benchmark of Hindi, Tamil or Telugu generation quality for 1-4B models (Gemma, Llama, Qwen, Sarvam-1).
3. An official list of offline Indian-language voices in Google's Speech Recognition & Synthesis app; measured time to first audio for those voices.
4. RTF of VITS-Rasa-13 or Indic Parler-TTS on a phone SoC.
5. KWS accuracy in real cricket-ground crowd noise; Indian-English or Hindi wake-word false rejects and false accepts.
6. Measured millisecond latency of USB-C to HDMI output on Android phones.
7. Independent viewership of local cricket streams (YouTube, CricHeroes, SportVot).
8. CricHeroes' highlight detection method (scorecard timestamps vs video AI).
9. An India-focused volleyball scoring app with TV or multi-device display.
10. The "GOAL" soccer commentary dataset (not found in searches); Hudl Focus volleyball highlights.
11. Whether AIKash (PlayVerse) is real or in use (single low-reliability source).

## Sources
Commentary research
1. AI-Generated Game Commentary survey - https://arxiv.org/html/2506.17294v1 ; https://www.ijcai.org/proceedings/2026/901 [S]
2. Low-latency real-time audio game commentary (parallel generation) - https://arxiv.org/abs/2606.13322 [F]
3. SoccerNet-Caption - https://arxiv.org/pdf/2304.04565 ; SoccerNet 2024 results https://arxiv.org/pdf/2409.10587 [S]
4. CMT-Bench (cricket commentary to tables) - https://arxiv.org/html/2510.18173v1 [S]
5. Automating Live Cricket Commentary (Hegde et al.) - https://link.springer.com/chapter/10.1007/978-981-16-6285-0_4 [S]
6. Cricket video-commentary LSTM datasheet - https://zzzqr.github.io/AIGGC-datasheet/datasets/ball-by-ball-cricket-commentary-generation-using-stateful-sequence-to-sequence-model [S]
7. HF Cricket-Commentary dataset - https://huggingface.co/datasets/VinitT/Cricket-Commentary [S]
8. Input Matters (LLM factual errors, NBA) - https://arxiv.org/abs/2510.21034v2 [F]
9. Live Football Commentary dataset (INLG 2025) - https://aclanthology.org/2025.inlg-main.13 [S]

Commentary products
10. IBM Wimbledon 2023 AI commentary release - https://uk.newsroom.ibm.com/2023-06-21-IBM-Brings-Generative-AI-Commentary-and-AI-Draw-Analysis-to-the-Wimbledon-Digital-Experience [F]
11. IBM at Wimbledon 2025 - https://uk.newsroom.ibm.com/IBM-at-Wimbledon-2025 [S]; NBC on Masters and US Open AI commentary - https://www.nbcnews.com/tech/innovation/us-open-ai-sports-commentary-masters-wimbledon-rcna95244 [S]; InsideHook - https://www.insidehook.com/daily_brief/sports/ai-generative-sports-commentary-wimbledon [S]
12. WSC Sports LLM commentary case (ZenML) - https://www.zenml.io/llmops-database/automated-sports-commentary-generation-using-llms.md [F]
13. Fox Colin Cowherd AI agent - https://elevenlabs.io/blog/fox-brings-colin-cowherd-ai-agent-to-the-fox-sports-app [S]
14. FanCode x CAMB.AI - https://www.camb.ai/news/fancode-partners-with-camb-ai-to-offer-multilingual-commentary-using-ai [F]
15. ElevenLabs x Star Sports - https://elevenlabs.io/blog/starsports [F]
16. JioStar/NVIDIA AI dialect commentary study - https://thesecretariat.in/article/ravi-shastri-in-bhojpuri-ian-bishop-in-tamil-you-heard-it-right [S]
17. JioStar IPL 2026 regional language figures - https://www.deccanchronicle.com/amp/sports/regional-language-emerges-as-impact-player-on-jiostars-record-breaking-tata-ipl-2026-presentation-1993595 [F]
18. JioStar ChatGPT IPL 2026 - https://www.newsbytesapp.com/news/science/jiostar-adds-openai-chatgpt-for-live-multilingual-ipl-2026-queries/tldr [S]; JioHotstar AI features - https://news24online.com/sports/jiohotstar-ai-powered-upgrades-voice-assistant-real-time-dubbing-immersive-viewing-features/622730/ [S]
19. CricHeroes US App Store listing - https://apps.apple.com/us/app/cricheroes-cricket-scoring-app/id1222844050 [F]
20. Stumps - The Cricket Scorer - https://apps.apple.com/app/id1487782108 [F]
21. CricDost - https://apps.apple.com/us/app/cricdost/id1367161611 [S]
22. AIKash Substack - https://tailfin.substack.com/p/indias-first-ai-cricket-commentator [F, low reliability]
23. Google AI Cricket Commentator (redirects) - https://ai.google.dev/competition/projects/ai-cricket-commentator [S]

On-device LLMs
24. LiteRT-LM overview benchmark (Gemma-4-E2B) - https://developers.google.com/edge/litert-lm/overview [F]
25. LiteRT Qualcomm NPU blog - https://developers.googleblog.com/en/unlocking-peak-performance-on-qualcomm-npu-with-litert/ [F]
26. ExecuTorch Llama README (OnePlus 12 table) - https://android.googlesource.com/platform/external/executorch/+/HEAD/examples/models/llama [F]
27. PyTorch "Unleashing AI mobile" - https://pytorch.org/blog/unleashing-ai-mobile/ [S]; Meta quantized Llama - https://ai.meta.com/blog/meta-llama-quantized-lightweight-models/ [S]
28. llama.cpp OpenCL S24 Ultra dev blog - https://dev.to/as1as/i-started-building-a-roguelike-rpg-powered-by-on-device-ai-4-4b2e [F]
29. Qualcomm NexaSDK blog - https://www.qualcomm.com/developer/blog/2025/11/nexa-ai-for-android-simple-way-to-bring-on-device-ai-to-smartphones-with-snapdragon [S]
30. ML Kit Prompt API alpha - https://android-developers.googleblog.com/2025/10/ml-kit-genai-prompt-api-alpha-release.html [S]; ML Kit GenAI overview - https://developers.google.com/ml-kit/genai [S]
31. Sarvam-1 - https://www.sarvam.ai/blogs/sarvam-1 [S]

TTS
32. Indic Parler-TTS model card - https://huggingface.co/ai4bharat/indic-parler-tts [F]
33. VITS-Rasa-13 sherpa-onnx export - https://huggingface.co/MatiasLin/sherpa-onnx-vits-rasa-13 [F]
34. Sarvam Bulbul v4 Flash blog - https://www.sarvam.ai/blogs/bulbul-v4-flash/ [F]; Bulbul docs - https://docs.sarvam.ai/api/getting-started/models/bulbul [S]; AWS listing - https://aws.amazon.com/marketplace/pp/prodview-rym4a2zcbdnns [S]
35. ML Kit GenAI TTS - https://developers.google.com/ml-kit/genai/text-to-speech/android [F]
36. Google AI Edge Gallery on-device ASR/TTS (Nov 2026) - https://developers.googleblog.com/en/on-device-speech-recognition-and-text-to-speech-in-google-ai-edge-gallery/ [F]
37. Android TTS internals blog - https://xckevin.github.io/en/blog/android-tts-texttospeech-engine/ [S]; Picovoice Android streaming TTS - https://picovoice.ai/blog/android-streaming-text-to-speech/ [S]
38. Speech Services (Wikipedia) - https://www.wikiwand.com/en/Speech_Services [S]
39. IndicF5 - https://huggingface.co/ai4bharat/IndicF5 [S]; Svara-TTS - https://huggingface.co/blog/kenpath/svara-tts-open-multilingual-speech-for-india [S]
40. VoxSherpa TTS - https://github.com/CodeBySonu95/VoxSherpa-TTS [S]
41. ElevenLabs v3 audio tags - https://elevenlabs.io/blog/v3-audiotags [S]

Voice / KWS
42. Picovoice wake-word benchmark - https://picovoice.ai/docs/benchmark/wake-word/ [F]; Picovoice multilingual blog - https://picovoice.ai/blog/multilingual-voice-user-interfaces [S]
43. openWakeWord README - https://raw.githubusercontent.com/dscripka/openWakeWord/HEAD/README.md [S]; LiveKit wakeword - https://github.com/livekit/livekit-wakeword [S]
44. AdaKWS - https://arxiv.org/pdf/2505.14600 [S]; On-device domain learning KWS - https://arxiv.org/pdf/2403.10549 [S]; Noisy KWS - https://par.nsf.gov/servlets/purl/10484456 [S]
45. Android SpeechRecognizer reference - https://developer.android.com/reference/android/speech/SpeechRecognizer [S]
46. Hindi-English on-device ASR test - https://hackernoon.com/testing-androids-on-device-speech-recognition-with-hindi-english-code-switching [F]
47. Hindi KWS CNN - https://www.alphaxiv.org/abs/2605.02928 [S]; Indian EmoSpeech - https://paperswithcode.com/paper/indian-emospeech-command-dataset-a-dataset [S]; Svarah - https://huggingface.co/datasets/ai4bharat/Svarah [S]

Highlights
48. CricHeroes AI-Powered Cricket Highlights blog - https://blog.cricheroes.com/ai-powered-cricket-highlights/ [F]
49. CricHeroes AI past-match insights - https://blog.cricheroes.com/ai-powered-past-match-insights.md [S]
50. Bořil et al., Interspeech 2010 - https://personal.utdallas.edu/~hynek/pdfs/Interspeech10_SportsHighlights.pdf [S]
51. Shukla, Automatic Cricket Highlight, CVPRW 2018 - https://openaccess.thecvf.com/content_cvpr_2018_workshops/papers/w34/Shukla_Automatic_Cricket_Highlight_CVPR_2018_paper.pdf [S]
52. Lightweight audio/video highlights - https://www.arxiv.org/pdf/2501.16100 [S]
53. NV Play cricket highlights software - https://www.nvplay.com/products/cricket-highlights-software [S]
54. Pixellot CricketTV - https://www.pixellot.tv/?p=66977 [S]; Pixellot India event - https://www.pixellot.tv/?p=94305 [S]
55. Veo capabilities by sport - https://support.veo.com/hc/en-us/articles/30159089390865 [S]; Veo pricing third-party - https://aitoolscoop.com/tool/veo/ [S]
56. Trace PlayerFocus - https://thefastmode.com/technology-solutions/31850-trace-introduces-playerfocus-ai-based-video-highlight-platform-for-youth-soccer-players [S]
57. SportsVisio App Store - https://apps.apple.com/gb/app/sportsvisio/id1611231433 [S]

Scoring / streaming / TV
58. CricHeroes blog (features, 2023) - https://blog.cricheroes.com/?p=436 [F]
59. CricHeroes live streaming page - https://cricheroes.com/live-stream-cricket-matches [S]; Score Ticker streamers - https://blog.cricheroes.com/star-score-ticker-streamers-april-2026.md [S, 404 on fetch]
60. OBS forum on CricHeroes score ticker - https://obsproject.com/forum/threads/looking-for-cricket-score-ticker-functions.120270 [S]
61. Khelo (Canopas) - https://khelo.canopas.com/ [S]; Ofside - https://apps.apple.com/in/app/ofside/id6762059751 [S]; Kali - https://play.google.com/store/apps/details?id=in.kali [S]
62. Volleyball apps: Ace Volleyball Scoreboard https://apps.apple.com/us/app/id586012889 ; VolleyWatch https://apps.apple.com/us/app/volleywatch/id1218295741 ; VB Scoreboard Basic https://apps.apple.com/us/app/vb-scoreboard-basic/id881684647 ; TNVL https://apps.apple.com/lt/app/tnvl/id6475762226 [S]
63. SportVot (Inc42, May 2026) - https://inc42.com/startups/how-sportvot-is-taking-live-sports-streaming-to-grassroots/ [F]; SportVot expansion - https://technode.global/2025/07/01/india-based-sportvot-expands-globally-with-focus-on-apac-mena-and-europe/ [S]; SportVot app - https://apps.apple.com/us/app/-/id6499264243 [S]
64. ISPL 2026 where to watch - https://www.sportsdunia.com/cricket-news/where-to-watch-ispl-live-streaming-schedule-details-2026 [S]
65. Pixel 8 DisplayPort output - https://www.androidauthority.com/google-pixel-8-displayport-support-june-feature-drop-3450476 [S]; Plugable Android 16 desktop mode - https://kb.plugable.com/en_US/how-to-use-android-16-desktop-mode-with-a-pixel-phone-and-usb-c-display-or-hub [S]
66. Chromecast latency: Android Police 2014 - https://www.androidpolice.com/2014/07/11/this-one-simple-trick-calculating-your-chromecast-screen-casting-latency-is-as-easy-as-pulling-out-your-camera/ [S]; Airtame - https://help.airtame.com/hc/en-us/articles/5131229897117 [S]; KTC - https://us.ktcplay.com/blogs/product-comparisons/miracast-vs-airplay-vs-chromecast-latency [S]; Apple dev forum - https://developer.apple.com/forums/thread/773938 [S]
