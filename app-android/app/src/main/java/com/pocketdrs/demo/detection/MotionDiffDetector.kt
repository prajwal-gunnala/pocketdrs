package com.pocketdrs.demo.detection

import com.pocketdrs.demo.decision.NPoint
import kotlin.math.abs

/**
 * Simple frame-difference motion detector (not an object classifier): compares each
 * sampled pixel in [region] with the previous frame and reports the centroid of the
 * changed pixels. The score is the fraction of sampled pixels that changed.
 */
class MotionDiffDetector(
    private val pixelThreshold: Int = 25,
    private val step: Int = 4,
) : BallDetector {
    private var prev: ByteArray? = null
    private var prevW = 0
    private var prevH = 0

    override fun detect(luma: ByteArray, width: Int, height: Int, region: Region): Detection {
        val last = prev
        val result = if (last == null || prevW != width || prevH != height || last.size != luma.size) {
            Detection(null, 0f)
        } else {
            val x0 = (region.left * width).toInt().coerceIn(0, width - 1)
            val x1 = (region.right * width).toInt().coerceIn(x0 + 1, width)
            val y0 = (region.top * height).toInt().coerceIn(0, height - 1)
            val y1 = (region.bottom * height).toInt().coerceIn(y0 + 1, height)
            var changed = 0; var total = 0; var sx = 0L; var sy = 0L
            var y = y0
            while (y < y1) {
                var x = x0
                while (x < x1) {
                    val i = y * width + x
                    val d = abs((luma[i].toInt() and 0xFF) - (last[i].toInt() and 0xFF))
                    total++
                    if (d > pixelThreshold) { changed++; sx += x; sy += y }
                    x += step
                }
                y += step
            }
            if (total == 0 || changed == 0) Detection(null, 0f)
            else Detection(NPoint(sx.toFloat() / changed / width, sy.toFloat() / changed / height), changed.toFloat() / total)
        }
        prev = luma.copyOf(); prevW = width; prevH = height
        return result
    }

    fun reset() { prev = null }
}
