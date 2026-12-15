package com.pocketdrs.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.pocketdrs.demo.ui.CalibrateScreen
import com.pocketdrs.demo.ui.HomeScreen
import com.pocketdrs.demo.ui.LiveScreen
import com.pocketdrs.demo.ui.PocketDrsTheme
import com.pocketdrs.demo.ui.ReviewScreen
import com.pocketdrs.demo.ui.RoleScreen
import com.pocketdrs.demo.ui.ScoreboardScreen

class MainActivity : ComponentActivity() {
    private val vm: AppViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PocketDrsTheme {
                Surface(Modifier.fillMaxSize(), color = com.pocketdrs.demo.ui.Brand.Background) {
                    val nav = rememberNavController()
                    NavHost(nav, startDestination = "home") {
                        composable("home") { HomeScreen(onCricket = { nav.navigate("role") }) }
                        composable("role") { RoleScreen(vm, onContinue = { nav.navigate(if (vm.calibration == null) "calibrate" else "live") }, onScore = { nav.navigate("score") }) }
                        composable("calibrate") { CalibrateScreen(vm, onDone = { nav.navigate("live") { popUpTo("role") } }) }
                        composable("live") { LiveScreen(vm, onReview = { nav.navigate("review") }, onRecalibrate = { nav.navigate("calibrate") }) }
                        composable("review") { ReviewScreen(vm, onBack = { nav.popBackStack() }) }
                        composable("score") { ScoreboardScreen(vm, onBack = { nav.popBackStack() }) }
                    }
                }
            }
        }
    }
}
