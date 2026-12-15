# PocketDRS: Technical Feasibility Evidence (compiled 2026-12-15)

Method: web search plus page fetches. Only facts seen in a source are stated. "Unverified" marks anything not confirmed on the page itself (for example, search-result snippets only, or pages that blocked fetching). Roboflow Universe pages returned HTTP 403 to fetch, so dataset sizes and licences from there come from search snippets only. Many sources are vendor, blog or preprint material, not peer-reviewed.

---

## 1. Papers and open source: cricket no-ball, run-out, ball detection and tracking

**Front-foot no-ball**
- Das et al. 2023, "Deep Transfer Learning-Based Foot No-Ball Detection in Live Cricket Match" [S1]. It builds a new dataset from non-striker's-end images labelled "legal" or "no ball", cropped to the crease area. It reports 0.98 accuracy; this is self-reported and I did not verify it. The paper itself says there has been minimal deep-learning research on no-ball recognition. Image count, frame rate and test conditions are unverified; the PMC page blocked my fetch.
- A Hugging Face prototype, FatimaNoorAI/cricket-rule-breaking [S2], uses a fine-tuned YOLOv8n to find the front foot near the crease and output legal or no-ball. It is described as an education prototype and not an officiating system. No metrics were checked.
- Crick-net [S3] covers waist-high no-balls, which is a different rule.
- Official practice: the ICC moved front-foot no-ball calls to the TV umpire. The umpire uses a Hawk-Eye freeze-frame and then slow-motion replay [S4, S5]. A 2016 trial averaged eight seconds from foot landing to call [S5]. I could not confirm the current ICC procedure for 2026. This benchmark matters for the pitch: a phone has to be fast and credible against the 8-second broadcast process.

**Run-out and stumping**
- A-Eye (Expert Systems with Applications) automates the third umpire's run-out call. On autonomously filmed run-out videos it is reported "efficient compared to the third umpire, and almost as accurate" [S6]. Exact figures are unverified.
- Amrita University 2015 paper [S7]: SURF, absolute difference and edge detection on the frame where the bails first deflect, comparing the popping crease against the bat or leg position. The method is classical image processing.
- I found no peer-reviewed paper on automated stumping detection. Stumping would build on the run-out approach.

**Cricket ball detection and tracking**
- Abbas et al. [S8] segment deliveries in broadcast footage with MobileNet and YOLO. They track the ball with a separate RetinaNet model. They released the data on IEEE DataPort [S9]: a ball-tracking set with 3k frames containing an annotated ball and 6k frames with none.
- arXiv 2510.18405 [S10] is a YOLOv8 cricket analysis system for pre-recorded video only (the authors say it is not for real-time use). Its ball set is just 257 Roboflow images (210/28/27). Ball detection trained from scratch scored mAP50 0.773 and mAP50-95 0.374. With COCO transfer learning it reached mAP50 0.9918 and mAP50-95 0.930, precision 0.968 and recall 0.978. Frame rate and hardware are not reported. The test set is only 27 images, so the high numbers are weak evidence. The paper detects pitch and ball only, with no stumps or bat.
- TrackNet [S11] is the canonical heatmap-based tracker for tiny, fast balls. It was built for tennis and badminton. The authors report 99.7% precision, 97.3% recall and 98.5% F1 on tennis. Input is 640x360. Later variants include TrackNetV4 [S12]. I found no cricket-specific TrackNet paper or dataset (not proof that none exists).
- BlurBall [S13] (table tennis) argues that motion blur carries velocity and direction information, so it should be a signal and not just noise. It labels the ball at the centre of the streak and uses multi-frame input.
- ByteTrack [S14] reports 80.3 MOTA, 77.3 IDF1 and 63.1 HOTA on MOT17 at 30 FPS on a V100. These are pedestrian results. A 2025 study of Kalman-based trackers, ByteTrack included, on racquetball [S15] found drift of 31-114 pixels average displacement error, which it calls unsuitable for precise tracking. Against the plan: ByteTrack may suit players but is a weak choice for the ball. A ball-specific tracker or a TrackNet-style model is a better fit (my inference, not a source claim).

**Phone-based ball tracking**
- I found no peer-reviewed paper on a smartphone cricket or baseball ball tracker. There are patents, such as Maiden AI's single-camera 3D track (including cricket, from a camera "such as a smart phone") [S16] and a multi-camera variant [S17]. Patents describe methods, not validated accuracy.
- An arXiv paper [S18] reconstructs a soccer ball's 3D trajectory from a single broadcast camera in under 2 seconds on a CPU. The authors say single-camera depth is fundamentally ambiguous.
- Mobile 4D reconstruction [S19] runs SLAM on phones and triangulates 2D poses into a 3D skeleton. No ball tracking.

---

## 2. Public datasets

All figures come from search snippets unless stated. Open each page and check the licence before use.

| Dataset | Content | Size | Licence | Notes |
|---|---|---|---|---|
| Roboflow "bat ball stumps detection" [S20] | bat, ball, stumps | unverified | CC BY 4.0 | Best class match |
| Roboflow "NEW BALL TRACKING" [S21] | cricket ball | unverified | CC BY 4.0 | No description |
| Roboflow "cricket-dataset-z2wkt" [S22] | ball, stump | unverified | not seen | |
| Roboflow "cricket-work" [S23] | 16 classes incl. ball, bat, stumps | unverified | not seen | |
| Roboflow "Cricket Bat detection" (lbwdrs) [S24] | bat | unverified | Public Domain | |
| Roboflow "cricket 2" (lbwdrs) [S25] | cricket; LBW project | unverified | unverified | Name suggests LBW DRS |
| Roboflow "Cricket Object Detection" (cricket-nlp) [S26] | cricket objects | unverified | CC BY 4.0 | |
| Roboflow "Stump Detection" [S27] | stumps | unverified | not seen | |
| IEEE DataPort ball tracking [S9] | ball / no-ball frames | 3k positive, 6k negative frames | unverified | From broadcast footage |
| Roboflow basketball (kisqs-workspace) [S28] | Ball, Person, Backboard, Hoop, Rim | unverified | unverified | Rim class present |
| Roboflow "people-basketball-rim-detect" [S29] | basketball, made-basket, people, rim, shoot | unverified | unverified | Has a "made-basket" class |
| Roboflow "basket_ball_a" [S30] | basketball | 503 images | unverified | |
| Roboflow "hoop shot detection" [S31] | hoop shot | 68 images | CC BY 4.0 | Tiny |
| Roboflow "basketball" (dontrepeatyourself) [S32] | basketball | unverified | CC BY 4.0 | |
| GitHub anishcd/basketball-shot-detection [S33] | Basketball, Rim (COCO format) | unverified | unverified | Faster R-CNN make/miss |

Gaps:
- Kaggle: the search returned no Kaggle dataset, so I cannot cite one.
- No academic basketball make/miss dataset and no travelling or double-dribble dataset turned up.
- Nearly all cricket data is broadcast or amateur footage, not high-frame-rate phone footage. Domain gap is likely and unquantified.
- Data from different Universe projects is of unknown quality, and their licences can differ. Self-collected 120/240 fps data will probably be needed (inference).

---

## 3. On-device performance

**YOLO nano**
- Academic benchmark on a Samsung Galaxy Tab S9 (Snapdragon 8 Gen 2) [S34]. It reports speed-up versus single-core CPU only; the absolute millisecond values are in charts I could not read. LiteRT 1.4.0 was used for the NPU runs and LiteRT Next 2.0.2 for CPU and GPU. NNAPI is not mentioned.

| Model | NPU INT8 | GPU (fp16 delegate) INT8 | CPU multi-core INT8 |
|---|---|---|---|
| YOLOv8n | 46.8x | 8x | 9.4x |
| YOLO11n | 32.4x | 6x | 7.2x |

  The table gives speed-up versus single-core CPU. Only one device (a tablet) was tested.
- Qualcomm AI Hub, YOLOv11 Detection quantized (INT8, NPU) [S35]: 1.833 ms on Galaxy S23 (Snapdragon 8 Gen 2), 1.202 ms on S24 (Snapdragon 8 Gen 3), 0.924 ms on Snapdragon 8 Elite QRD. Precision and input size were not checked. Vendor numbers measure the model call only, using QNN, and exclude pre- and post-processing and camera.
- A mid-range counterpoint [S36]: one project reports YOLOv8n INT8 on a Dimensity 7020 (Moto G Power 5G) at 75-117 ms through NNAPI on the GPU shim, 77 ms on XNNPACK CPU, and about 355 ms on the NPU shim. Its README gives conflicting figures (155 ms, 273 ms and 618 ms). It is a third-party project and I did not validate it.
- Takeaway: flagship Snapdragon NPUs run YOLO nano in low milliseconds. Mid-range chips can take tens to hundreds of milliseconds. Anything real-time at 240 fps (4.2 ms per frame) is beyond what the sources show except for NPU on flagships. The plan's record-then-analyse design avoids this requirement.
- I found no measured YOLO11n INT8 figure for the LiteRT GPU delegate or NNAPI in absolute ms on a phone. Ultralytics' LiteRT doc [S37] gives benchmarks for YOLO26n on a Snapdragon 8 Elite Gen 5 phone, which I did not read in detail.

**MediaPipe Pose Landmarker**
- Official guide [S38]: lite, full and heavy bundles, 256x256x3 input, 33 3D landmarks. It states no latency.
- Legacy MediaPipe Pose docs reportedly list Pixel 3 TFLite GPU latency of about 53 ms heavy, 25 ms full and 20 ms lite. I saw this only through a search summary and could not open the page, so it is **unverified**. It is 2019-era hardware.
- Qualcomm AI Hub shows sub-millisecond NPU times for the detector stage (0.78 to 0.841 ms on S23) [S39]. These are not a full pose pipeline and not Pixel numbers.
- Overall: I found no modern official Android latency table for Pose Landmarker.

---

## 4. Android high-speed capture

- CameraX 1.5 high-speed API [S40]: `Recorder.getHighSpeedVideoCapabilities(cameraInfo)` and `HighSpeedVideoSessionConfig`. Frame rates are queried per device. The post cites 120 and 240 fps as common, and 480 fps in one example. The API is **experimental** (needs `ExperimentalHighSpeedVideo` and `ExperimentalSessionConfig` opt-in). The sample uses camera-video 1.5.1.
- Two outputs: a true high-frame-rate file, or `setSlowMotionEnabled(true)`, which saves a 30 fps file for 4x (120 fps) or 8x (240 fps) slow motion.
- Preview is limited by the camera system to a standard rate of at least 30 FPS while VideoCapture runs at the high rate [S40].
- Device support depends on manufacturer CamcorderProfile entries (`QUALITY_HIGH_SPEED_1080P` and `_720P`). If these are missing, `getHighSpeedVideoCapabilities()` returns null and binding throws `IllegalArgumentException`. Support is confirmed on Pixel phones, Motorola Edge 30, OPPO Find N2 Flip and Sony Xperia 1 V. A phone's own slow-motion mode does not guarantee the API works [S40].
- Camera2 constrained high-speed sessions [S41]: for 120 fps and above, only on devices advertising the capability. Requests must use `createHighSpeedRequestList` and `setRepeatingBurst` or `captureBurst`. With preview and recording, the FPS range must be fixed. Preview runs at 30 fps or higher and recording at the maximum fps. Frames are batched. Session creation can take several hundred ms. The older method was deprecated in API 30 in favour of `SESSION_HIGH_SPEED`.
- Samsung forum reports [S42]: Galaxy S20 Plus and Ultra did not support 120 or 240 fps in the high-speed session, while base S20 and Pixel did. Treat as anecdotal.
- **Live analysis:** a CameraX developer-group answer from a Google engineer says `ImageReader` is not a supported surface for constrained high-speed sessions. The only supported path is sending frames to an encoder, and there is no short-term roadmap for more flexibility [S43]. That thread predates 2026 and the CameraX 1.5 API, so re-test. This supports the plan's record-then-analyse design. Decoding the saved file for analysis is needed.
- The CameraX blog says nothing about exposure time or low-light behaviour at 240 fps. Resolution at high-speed is limited to what the CamcorderProfile lists (720p or 1080p qualities) (inference from the profile names).

---

## 5. Multi-phone sync and triangulation

- Wireless Software Synchronization of Multiple Distributed Cameras [S44]: leader phone on WiFi hotspot, NTP-style clock exchange, then frame-phase alignment. Claims under 250 µs on commodity hardware. Two Pixel 3s showed a maximum error of 121 µs. Clock sync alone gives only about half a frame of accuracy. Naive wired, Bluetooth and WiFi triggering had maximum errors of 180 ms, 200 ms and 677 ms. Tested on Pixel 1, 2 and 3 only. Android implementation open-sourced as libsoftwaresync. Needs frame timestamps in the device clock domain. Phase alignment may need device-specific modelling and took about 3 seconds on a Pixel 3 (reset sampling about 120 seconds). Unclear whether it works in a high-speed session; unverified.
- Sub-millisecond Video Synchronization of Multiple Android Smartphones [S45]: public Android app. The abstract says sub-millisecond accuracy, with a generalised timestamp model tested on 47 devices. Clock drift is under 1.2 ms per minute for most devices. The search summary mentioned under 300 µs in a lights test, which I did not confirm.
- SymCam [S46]: NTP plus fiducial marker calibration of shutter lag for sub-frame sync (details unverified).
- Mobile 4D reconstruction [S19]: decentralised triggering over wireless, equal in performance to NTP-based sync, six handheld phones, 3D skeleton by triangulating 2D poses. Numeric accuracy not in the abstract.
- At 240 fps one frame is 4.17 ms, so sub-millisecond sync is well inside one frame (arithmetic from the stated rate). I found no paper that triangulates a cricket ball from two phones at 240 fps. The Maiden AI patent [S17] proposes multi-phone 3D tracking, with no validated accuracy seen.
- LBW needs ball trajectory prediction beyond the pad, which is a different accuracy class. I found no evidence of phone-based LBW accuracy.

---

## 6. Phone-to-TV output

- Pixel 8 and newer have DisplayPort Alt Mode; Pixel 7 and earlier cannot output video over USB-C. Desktop Mode on an external display needs Android 16 QPR1 Beta or later [S47, a hub vendor's support article]. Android Authority reported Pixel 8 display output arriving in 2024 [S48]. A 2023 Google forum post said it worked only through DisplayLink docks [S49]. Sources conflict on timing.
- Samsung DeX works over USB-C or an HDMI adapter on flagships [S50, secondary]. There is no authoritative list of DP-Alt-Mode phones; third-party lists exist [S51].
- Casting latency: only vendor or blog figures. Chromecast about 150-350 ms [S52] or 300-600 ms [S53]. Miracast 20-100 ms [S53] or 100-350 ms at 1080p [S52]. An old Android Police test estimated Chromecast under 100 ms near the router [S54]. Android dropped built-in Miracast in 6.0 although some OEMs keep it [S55]. All unverified and non-rigorous. For a replay review, latency of a few hundred ms is acceptable; wired output avoids it.

---

## 7. Risks and published mitigations

| Risk | Evidence | Mitigation found |
|---|---|---|
| Motion blur on a small fast ball | Blur depends on ball speed and exposure time [S13]. High-exposure blur is a known issue for sports-ball detectors | Multi-frame input and TrackNet-style models; treat the blur streak as a signal [S13]. Short exposure is implied but I found no recommended exposure setting. Classical deblurring is poor for small objects [S13] |
| Kalman-based tracking drift on erratic ball | 31-114 px drift in racquetball [S15] | Physics-guided methods exist [S15 sibling paper]. Not tested on cricket |
| Small training sets | Cricket ball set of 257 images [S10]; mAP50-95 0.374 from scratch vs 0.930 with transfer learning | COCO pretraining |
| Domain gap | Public data is broadcast footage; authors flag zoom and angle sensitivity [S10] | Collect phone 240 fps data (inference) |
| fps limits | 240 fps gives 4.17 ms per frame; preview is at least 30 fps only [S40]; no live analysis in high-speed mode [S43] | Record then analyse |
| Device fragmentation | Missing profiles give null capabilities [S40]; Samsung reports [S42] | Runtime check and a supported-device list |
| Occlusion (foot vs crease, bat and pad) | Not quantified in sources found | Second angle; pose landmarks. No published mitigation found for the phone setting |
| Lighting | Cited as a challenge in [S10]; no quantified study | Not found |
| Single-camera depth ambiguity | [S18] | Known ball size, physics model [S16], or second phone |
| Sync across phones | [S44] | Software sync, but see caveats in section 5 |

---

## Feasibility verdicts

| Feature | Verdict | Reasons |
|---|---|---|
| High-speed capture, record then analyse (CameraX 1.5) | **Amber** | API exists and 120/240 fps is common, but it is experimental, device-dependent (null on some phones), the preview is only at least 30 fps, and live frame access is unsupported [S40, S43]. The record-then-analyse design fits the constraint. |
| Court and crease mapping by homography from taps | **Green (unverified in sources)** | No source found testing this. It is standard geometry from a fixed camera. Accuracy depends on a stable phone, so I rate it from general knowledge, not a source. |
| Front-foot no-ball | **Amber** | Only one self-reported paper (0.98 accuracy) and one hobby prototype [S1, S2]. Official TV process uses a dedicated view and takes about 8 seconds [S5]. A phone sees the crease from one angle, and a foot over the line against a painted line is a sub-pixel question at distance. Likely feasible with confidence bands and tight camera placement; no precision figure exists. |
| Run-out | **Amber** | Classical-vision prototypes exist [S6, S7]. Needs bails, bat or foot and crease in one frame. Ground contact timing is the hard part, and 240 fps helps. No quantified result I could verify. |
| Stumping | **Amber/Red** | No paper found. Needs foot-behind-crease at the moment of bail removal. Occlusion by keeper and batter is likely. Treat as later. |
| Cricket ball, stump and bat detection | **Amber** | Many Roboflow sets, some CC BY 4.0 [S20, S21], but sizes are unverified and small published sets [S10]. Ball detection reached mAP50 0.99 on 27 test images, which is weak evidence. |
| Ball tracking with ByteTrack | **Red as specified** | Evidence says Kalman-based trackers drift on fast tiny balls [S15]. Use a TrackNet-style or detection-plus-physics approach instead. Players are fine with ByteTrack. |
| YOLO nano INT8 on device | **Amber** | Flagship NPUs run in low milliseconds [S35]; a mid-range chip took 75-355 ms [S36]. Offline analysis tolerates this, but a long 240 fps clip multiplies cost (a 5 s clip is 1,200 frames, arithmetic). Real-time is not needed. |
| MediaPipe Pose for feet | **Amber** | No modern latency numbers found. Pose is general-purpose, and feet landmarks on small, blurred, distant bowlers are unverified. |
| Basketball make/miss | **Green/Amber** | Several rim and ball datasets exist, including a "made-basket" class [S28, S29], and shot-detection projects work [S33]. Licences and sizes need checking. Make/miss is the easiest feature. |
| Travelling and double dribble | **Red** | No dataset or paper found. Needs step counting and ball-hand contact, and rule interpretation is subjective. |
| Slow-mo replay | **Green** | CameraX supports it directly [S40]. |
| Output to TV | **Amber** | Wired output depends on phone support (Pixel 8+ and Samsung flagships per secondary sources). Casting latency is a few hundred ms per blogs. |
| Second phone sync | **Amber** | Open-source sync with sub-millisecond claims exists [S44, S45], but it was tested on old Pixels, may conflict with high-speed sessions, and is unproven for this use. |
| 3D / LBW | **Red (for now)** | No evidence of phone-based accuracy sufficient for LBW. Patents only [S17]. |

Overall: a record-then-analyse "review" tool with a confidence band (not a binding DRS verdict) looks buildable for basketball make/miss and for cricket line calls with assisted human judgement. Verdict-grade accuracy is unsupported by anything I found.

---

## Sources

S1. https://pmc.ncbi.nlm.nih.gov/articles/PMC10299879/ (also https://www.ncbi.nlm.nih.gov/pmc/articles/PMC10299879/)
S2. https://huggingface.co/FatimaNoorAI/cricket-rule-breaking
S3. https://arxiv.org/pdf/1805.05974
S4. https://icc-cricket.com/news/front-foot-no-ball-technology-introduced-by-icc
S5. https://www.espncricinfo.com/ci/content/story/1196856.html
S6. https://datalearner.com/academic/journal-papers/0957-4174/volumes-and-issues/184/paper-detail/83019
S7. https://amrita.edu/publication/automating-runout-decisions-in-cricket-using-image-processing
S8. https://arxiv.org/abs/2211.12009v1
S9. https://ieee-dataport.org/node/15628
S10. https://arxiv.org/html/2510.18405v1
S11. https://arxiv.org/pdf/1907.03698
S12. https://arxiv.org/pdf/2409.14543
S13. https://arxiv.org/pdf/2509.18387
S14. https://ar5iv.arxiv.org/html/2110.06864
S15. https://arxiv.org/html/2509.18451v1
S16. https://patents.justia.com/patent/11615540
S17. https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/12154284
S18. https://arxiv.org/pdf/2506.07981
S19. https://arxiv.org/abs/2103.07883
S20. https://universe.roboflow.com/crack-detection-dfc3k/bat-ball-stumps-detection
S21. https://universe.roboflow.com/cricket-ball-tracking-dataset/new-ball-tracking
S22. https://universe.roboflow.com/cricket-ball-tracking-dataset/cricket-dataset-z2wkt
S23. https://universe.roboflow.com/ronith/cricket-work
S24. https://universe.roboflow.com/lbwdrs/cricket-bat-detection-hlbdq
S25. https://universe.roboflow.com/lbwdrs/cricket-2-7snzq
S26. https://universe.roboflow.com/cricket-nlp/cricket-object-detection/dataset/
S27. https://universe.roboflow.com/cricket-ball-detection/stump-detection-ubwyt
S28. https://universe.roboflow.com/kisqs-workspace/basketball-detection-1tcfd
S29. https://universe.roboflow.com/baketball-final-project/people-basketball-rim-detect
S30. https://universe.roboflow.com/annotation-joghk/basket_ball_a
S31. https://universe.roboflow.com/baskettttttt/hoop-shot-detection
S32. https://universe.roboflow.com/dontrepeatyourself/basketball-dntcj
S33. https://github.com/anishcd/basketball-shot-detection
S34. https://arxiv.org/html/2511.13453v1
S35. https://huggingface.co/qualcomm/YOLOv11-Detection-Quantized
S36. https://hexdocs.pm/nx_tflite_mob/yolo_walkthrough.html
S37. https://docs.ultralytics.com/es/integrations/litert
S38. https://developers.google.com/edge/mediapipe/solutions/vision/pose_landmarker/android
S39. https://huggingface.co/qualcomm/MediaPipe-Pose-Estimation
S40. https://developer.android.com/blog/posts/high-speed-capture-and-slow-motion-video-with-camera-x-1-5
S41. https://developer.android.com/reference/android/hardware/camera2/CameraConstrainedHighSpeedCaptureSession
S42. https://forum.developer.samsung.com/t/a-bug-in-the-camera2api-high-speed-recording-session/11620
S43. https://groups.google.com/a/android.com/g/camerax-developers/c/8I215wm9f8Y
S44. https://ar5iv.arxiv.org/html/1812.09366
S45. https://arxiv.org/abs/2107.00987
S46. https://tickets-felicity.iiit.ac.in/images/ConferencePapers/2017/SymCam.pdf
S47. https://kb.plugable.com/how-to-use-android-16-desktop-mode-with-a-pixel-phone-and-usb-c-display-or-hub
S48. https://www.androidauthority.com/google-pixel-8-display-output-3424412
S49. https://support.google.com/fi/thread/237769027/pixel-8-pro-usb-type-c-external-display-output?hl=en
S50. https://www.wikipedia.com/wiki/Draft:List_of_second_screen_supported_mobile_devices
S51. https://uperfect.com/blogs/wikimonitor/list-of-smartphones-with-displayport-alt-mode
S52. https://techyorker.com/?p=705138
S53. https://www.1001tvs.com/?p=8750
S54. https://www.androidpolice.com/2014/07/11/this-one-simple-trick-calculating-your-chromecast-screen-casting-latency-is-as-easy-as-pulling-out-your-camera/
S55. https://en.wikipedia.com/wiki/Miracast
