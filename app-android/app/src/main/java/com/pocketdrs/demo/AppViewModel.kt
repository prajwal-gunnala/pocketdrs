package com.pocketdrs.demo

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.pocketdrs.demo.calibration.CalibrationStore
import com.pocketdrs.demo.decision.NPoint
import com.pocketdrs.demo.decision.RuleEngine
import com.pocketdrs.demo.decision.Verdict
import com.pocketdrs.demo.decision.VerdictType

enum class Role(val title: String, val blurb: String) {
    CALLER("Caller", "Live calls: whistle + spoken verdict"),
    RECORDER("Recorder", "Slow-mo clips for review"),
    HUB("Hub", "Score + sync"),
    LINE("Line", "Boundary / crease"),
}

/** What the live analyser saw at the moment motion crossed the crease line. */
data class CrossingEvent(val point: NPoint, val confidence: Float, val occlusion: Float)

class AppViewModel(app: Application) : AndroidViewModel(app) {
    private val store = CalibrationStore(app)
    private val rules = RuleEngine()

    var role by mutableStateOf<Role?>(null)
    var calibration by mutableStateOf(store.load())
        private set
    var lastEvent by mutableStateOf<CrossingEvent?>(null)

    fun saveCalibration(points: List<NPoint>) { store.save(points); calibration = points }

    // Scoreboard
    var runs by mutableIntStateOf(0)
    var wickets by mutableIntStateOf(0)
    var balls by mutableIntStateOf(0)
    val overs: String get() = "${balls / 6}.${balls % 6}"

    /**
     * Calibration: points 0-1 are the popping-crease line, points 2-3 mark the legal
     * (batter) side. The "beyond" side is the opposite one.
     */
    fun verdict(): Verdict {
        val c = calibration
        val e = lastEvent
        if (c == null || e == null) return Verdict(VerdictType.UNSURE, 0f, "view blocked · players decide")
        val mid = NPoint((c[2].x + c[3].x) / 2, (c[2].y + c[3].y) / 2)
        val legal = rules.signedSide(mid, c[0], c[1])
        val beyondSign = if (legal > 0f) -1 else 1
        return rules.judge(e.point, c[0], c[1], e.confidence, e.occlusion, beyondSign)
    }
}
