package com.pocketdrs.demo.decision

enum class VerdictType { NO_BALL, FAIR_DELIVERY, UNSURE }

data class Verdict(val type: VerdictType, val confidence: Float, val reason: String)

/** A point in normalized image coordinates (0..1, origin top-left). */
data class NPoint(val x: Float, val y: Float)

/**
 * Front-foot no-ball rule: the foot's landing point must not be beyond the
 * popping-crease line. "Beyond" = on the side of the line the bowler is
 * delivering towards, given by [beyondSign] (+1 or -1 of the signed side).
 */
class RuleEngine(private val minConfidence: Float = 0.6f, private val maxOcclusion: Float = 0.5f) {

    /**
     * @param footLanding where the front foot landed (normalized)
     * @param creaseA first end of the popping-crease line
     * @param creaseB second end of the popping-crease line
     * @param detectionConfidence 0..1 confidence of the foot-landing estimate
     * @param occlusion 0..1 fraction of the frame judged blocked
     * @param beyondSign sign of side(point) that counts as "beyond" the line
     */
    fun judge(
        footLanding: NPoint,
        creaseA: NPoint,
        creaseB: NPoint,
        detectionConfidence: Float,
        occlusion: Float = 0f,
        beyondSign: Int = 1,
    ): Verdict {
        if (occlusion > maxOcclusion || detectionConfidence < minConfidence) {
            return Verdict(VerdictType.UNSURE, detectionConfidence.coerceIn(0f, 1f), "view blocked · players decide")
        }
        val side = signedSide(footLanding, creaseA, creaseB)
        val beyond = side * beyondSign > 0f
        return if (beyond) {
            Verdict(VerdictType.NO_BALL, detectionConfidence, "foot landed beyond the crease")
        } else {
            Verdict(VerdictType.FAIR_DELIVERY, detectionConfidence, "foot behind the crease")
        }
    }

    /** Cross product sign: which side of line A->B the point is on. */
    fun signedSide(p: NPoint, a: NPoint, b: NPoint): Float =
        (b.x - a.x) * (p.y - a.y) - (b.y - a.y) * (p.x - a.x)
}
