package com.pocketdrs.demo.detection

import com.pocketdrs.demo.decision.NPoint

/** Result of analysing one frame. [location] is normalized (0..1), null when nothing found. */
data class Detection(val location: NPoint?, val score: Float)

/** Placeholder interface. A real model (YOLO via LiteRT) is planned to implement it later. */
interface BallDetector {
    /** @param luma row-major 8-bit luminance plane, [width] x [height]. */
    fun detect(luma: ByteArray, width: Int, height: Int, region: Region): Detection
}

/** Normalized rectangle region of interest. */
data class Region(val left: Float, val top: Float, val right: Float, val bottom: Float)
