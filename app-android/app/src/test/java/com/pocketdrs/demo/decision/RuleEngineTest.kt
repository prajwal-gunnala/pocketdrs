package com.pocketdrs.demo.decision

import org.junit.Assert.assertEquals
import org.junit.Test

class RuleEngineTest {
    // Horizontal crease at y = 0.5, left to right. For this line, y > 0.5 gives a
    // negative signedSide, so beyondSign = 1 means "below the line is beyond".
    private val a = NPoint(0.1f, 0.5f)
    private val b = NPoint(0.9f, 0.5f)
    private val engine = RuleEngine()

    @Test fun footBehindCreaseIsFair() {
        val v = engine.judge(NPoint(0.5f, 0.4f), a, b, 0.9f, beyondSign = 1)
        assertEquals(VerdictType.FAIR_DELIVERY, v.type)
    }

    @Test fun footBeyondCreaseIsNoBall() {
        val v = engine.judge(NPoint(0.5f, 0.6f), a, b, 0.9f, beyondSign = 1)
        assertEquals(VerdictType.NO_BALL, v.type)
        assertEquals(0.9f, v.confidence, 0.001f)
    }

    @Test fun lowConfidenceIsUnsure() {
        val v = engine.judge(NPoint(0.5f, 0.6f), a, b, 0.55f, beyondSign = 1)
        assertEquals(VerdictType.UNSURE, v.type)
    }

    @Test fun occludedFrameIsUnsureEvenWithHighConfidence() {
        val v = engine.judge(NPoint(0.5f, 0.6f), a, b, 0.95f, occlusion = 0.7f, beyondSign = 1)
        assertEquals(VerdictType.UNSURE, v.type)
    }

    // Whole-foot rule (Law 21.5.2): fair if any part of the foot lands behind the line.
    @Test fun heelBehindToeOverIsFair() {
        val heel = NPoint(0.5f, 0.45f); val toe = NPoint(0.5f, 0.58f)
        val v = engine.judgeFoot(listOf(heel, toe), a, b, 0.9f, beyondSign = 1)
        assertEquals(VerdictType.FAIR_DELIVERY, v.type)
    }

    @Test fun wholeFootBeyondIsNoBall() {
        val heel = NPoint(0.5f, 0.52f); val toe = NPoint(0.5f, 0.64f)
        val v = engine.judgeFoot(listOf(heel, toe), a, b, 0.9f, beyondSign = 1)
        assertEquals(VerdictType.NO_BALL, v.type)
    }

    @Test fun noFootPointsIsUnsure() {
        val v = engine.judgeFoot(emptyList(), a, b, 0.9f, beyondSign = 1)
        assertEquals(VerdictType.UNSURE, v.type)
    }

    @Test fun exactlyAtThresholdIsDecided() {
        val v = engine.judge(NPoint(0.5f, 0.4f), a, b, 0.6f, beyondSign = 1)
        assertEquals(VerdictType.FAIR_DELIVERY, v.type)
    }
}
