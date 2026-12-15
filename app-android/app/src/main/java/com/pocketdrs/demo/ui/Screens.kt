package com.pocketdrs.demo.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pocketdrs.demo.AppViewModel
import com.pocketdrs.demo.Role

@Composable
fun Wordmark(size: Int = 40) = Text(
    buildAnnotatedString {
        withStyle(SpanStyle(color = Brand.Navy)) { append("Pocket") }
        withStyle(SpanStyle(color = Brand.Teal)) { append("DRS") }
    },
    fontSize = size.sp, fontWeight = FontWeight.ExtraBold,
)

@Composable
fun HomeScreen(onCricket: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Wordmark(44)
        Text("Every match deserves a review.", color = Brand.Slate, fontSize = 18.sp)
        Spacer(Modifier.height(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            SportCard("Cricket", "Ready", true, Modifier.weight(1f), onCricket)
            SportCard("Volleyball", "Coming soon", false, Modifier.weight(1f)) {}
            SportCard("Basketball", "Coming soon", false, Modifier.weight(1f)) {}
        }
    }
}

@Composable
private fun SportCard(name: String, note: String, enabled: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Card(
        modifier.height(110.dp).then(if (enabled) Modifier.clickable(onClick = onClick) else Modifier),
        colors = CardDefaults.cardColors(containerColor = if (enabled) Brand.Teal else Color(0xFFE2E8F0)),
    ) {
        Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center) {
            Text(name, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = if (enabled) Color.White else Brand.Slate)
            Text(note, color = if (enabled) Color.White else Brand.Slate)
        }
    }
}

@Composable
fun RoleScreen(vm: AppViewModel, onContinue: () -> Unit, onScore: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Wordmark(28)
        Text("What is this phone's job?", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Role.entries.forEach { r ->
                val selected = vm.role == r
                Card(
                    Modifier.weight(1f).height(110.dp).clickable { vm.role = r },
                    border = BorderStroke(if (selected) 3.dp else 1.dp, if (selected) Brand.Teal else Color(0xFFCBD5E1)),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(r.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text(r.blurb, fontSize = 13.sp, color = Brand.Slate)
                    }
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { if (vm.role == Role.HUB) onScore() else onContinue() }, enabled = vm.role != null,
                colors = ButtonDefaults.buttonColors(containerColor = Brand.Teal)) {
                Text(if (vm.role == Role.HUB) "Open scoreboard" else "Continue")
            }
            if (vm.role != null && vm.role != Role.HUB) OutlinedButton(onClick = onScore) { Text("Scoreboard") }
        }
    }
}

@Composable
fun ScoreboardScreen(vm: AppViewModel, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            TextButton(onClick = onBack) { Text("Back") }
            Text("${vm.runs}/${vm.wickets}", fontSize = 48.sp, fontWeight = FontWeight.ExtraBold)
            Text("Overs ${vm.overs}", fontSize = 24.sp, color = Brand.Slate)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(1, 2, 4, 6).forEach { r -> Button(onClick = { vm.runs += r; vm.balls++ }) { Text("+$r") } }
            Button(onClick = { vm.balls++ }) { Text("Dot") }
            Button(onClick = { vm.wickets = (vm.wickets + 1).coerceAtMost(10); vm.balls++ },
                colors = ButtonDefaults.buttonColors(containerColor = Brand.Orange)) { Text("Wicket") }
            Button(onClick = { vm.runs++ }, colors = ButtonDefaults.buttonColors(containerColor = Brand.Slate)) { Text("Wide / no-ball +1") }
        }
        OutlinedButton(onClick = { vm.runs = 0; vm.wickets = 0; vm.balls = 0 }) { Text("Reset") }
    }
}
