package com.pocketdrs.demo.calibration

import android.content.Context
import com.pocketdrs.demo.decision.NPoint

/** Saves the 4 crease corner points (normalized 0..1) in SharedPreferences. */
class CalibrationStore(context: Context) {
    private val prefs = context.getSharedPreferences("calibration", Context.MODE_PRIVATE)

    fun save(points: List<NPoint>) {
        require(points.size == 4)
        prefs.edit().apply {
            points.forEachIndexed { i, p -> putFloat("x$i", p.x); putFloat("y$i", p.y) }
            putBoolean("set", true)
        }.apply()
    }

    fun load(): List<NPoint>? {
        if (!prefs.getBoolean("set", false)) return null
        return (0..3).map { NPoint(prefs.getFloat("x$it", 0f), prefs.getFloat("y$it", 0f)) }
    }
}
