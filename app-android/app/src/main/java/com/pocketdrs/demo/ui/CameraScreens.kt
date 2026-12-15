package com.pocketdrs.demo.ui

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.video.Recorder
import androidx.camera.video.VideoCapture
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.media3.common.PlaybackParameters
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.pocketdrs.demo.AppViewModel
import com.pocketdrs.demo.CrossingEvent
import com.pocketdrs.demo.audio.CallAnnouncer
import com.pocketdrs.demo.camera.CameraPreview
import com.pocketdrs.demo.camera.ClipRecorder
import com.pocketdrs.demo.decision.NPoint
import com.pocketdrs.demo.decision.RuleEngine
import com.pocketdrs.demo.decision.VerdictType
import com.pocketdrs.demo.detection.MotionDiffDetector
import com.pocketdrs.demo.detection.Region
import kotlinx.coroutines.delay

@Composable
private fun CameraGate(content: @Composable () -> Unit) {
    val ctx = LocalContext.current
    var granted by remember { mutableStateOf(ContextCompat.checkSelfPermission(ctx, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted = it }
    LaunchedEffect(Unit) { if (!granted) launcher.launch(Manifest.permission.CAMERA) }
    if (granted) content() else Box(Modifier.fillMaxSize(), Alignment.Center) {
        Button(onClick = { launcher.launch(Manifest.permission.CAMERA) }) { Text("Allow camera") }
    }
}

/** 16:9 box so the camera frame and the overlay share the same normalized coordinates. */
@Composable
private fun FrameBox(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) =
    Box(modifier.aspectRatio(16f / 9f).background(Color.Black), content = content)

@Composable
fun CalibrateScreen(vm: AppViewModel, onDone: () -> Unit) {
    val pts = remember { mutableStateListOf<NPoint>() }
    val labels = listOf("1 crease left", "2 crease right", "3 back left", "4 back right")
    CameraGate {
        Row(Modifier.fillMaxSize().padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            FrameBox(Modifier.weight(1f).align(Alignment.CenterVertically)) {
                CameraPreview(Modifier.fillMaxSize())
                Canvas(Modifier.fillMaxSize().pointerInput(Unit) {
                    detectTapGestures { o ->
                        if (pts.size < 4) pts.add(NPoint(o.x / size.width, o.y / size.height))
                    }
                }) { drawCrease(pts, size.width, size.height) }
            }
            Column(Modifier.width(220.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Wordmark(24)
                Text("Calibrate", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text(if (pts.size < 4) "Tap: ${labels[pts.size]}" else "All 4 points set", color = Brand.Slate)
                Text("Points 1-2 = popping crease line; 3-4 = batter's (legal) side.", fontSize = 12.sp, color = Brand.Slate)
                OutlinedButton(onClick = { pts.clear() }) { Text("Reset") }
                Button(onClick = { vm.saveCalibration(pts.toList()); onDone() }, enabled = pts.size == 4,
                    colors = ButtonDefaults.buttonColors(containerColor = Brand.Teal)) { Text("Done") }
            }
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawCrease(pts: List<NPoint>, w: Float, h: Float) {
    val teal = Brand.Teal
    val o = pts.map { Offset(it.x * w, it.y * h) }
    if (o.size >= 2) drawLine(teal, o[0], o[1], strokeWidth = 6f)
    if (o.size >= 3) drawLine(teal.copy(alpha = 0.5f), o[1], o[2], strokeWidth = 3f)
    if (o.size >= 4) {
        drawLine(teal.copy(alpha = 0.5f), o[2], o[3], strokeWidth = 3f)
        drawLine(teal.copy(alpha = 0.5f), o[3], o[0], strokeWidth = 3f)
    }
    o.forEach { drawCircle(teal, 14f, it); drawCircle(Color.White, 6f, it) }
}

@Composable
fun LiveScreen(vm: AppViewModel, onReview: () -> Unit, onRecalibrate: () -> Unit) {
    val ctx = LocalContext.current
    val cal = vm.calibration
    val announcer = remember { CallAnnouncer(ctx) }
    val recorder = remember { ClipRecorder(ctx) }
    DisposableEffect(Unit) { onDispose { announcer.release() } }

    var call by remember { mutableStateOf<String?>(null) }
    var recording by remember { mutableStateOf(false) }
    var capture by remember { mutableStateOf<VideoCapture<Recorder>?>(null) }
    LaunchedEffect(call) { if (call != null) { delay(4000); call = null } }

    val analyzer = remember(cal) {
        if (cal == null) null else CreaseAnalyzer(cal) { ev ->
            vm.lastEvent = ev
            val v = vm.verdict()
            val text = if (v.type == VerdictType.UNSURE) "UNSURE" else "NO BALL?"
            call = text
            announcer.announce(if (v.type == VerdictType.UNSURE) "Unsure. Players decide." else "Possible no ball. Tap review.")
        }
    }

    CameraGate {
        Row(Modifier.fillMaxSize().padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            FrameBox(Modifier.weight(1f).align(Alignment.CenterVertically)) {
                CameraPreview(Modifier.fillMaxSize(), analyzer = analyzer, onVideoCapture = { capture = it })
                Canvas(Modifier.fillMaxSize()) { if (cal != null) drawCrease(cal, size.width, size.height) }
                call?.let {
                    Column(Modifier.align(Alignment.TopCenter).padding(12.dp).background(Brand.Orange, RoundedCornerShape(12.dp)).padding(horizontal = 24.dp, vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(it, color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.ExtraBold)
                        Text("Tap REVIEW", color = Color.White, fontSize = 16.sp)
                    }
                }
            }
            Column(Modifier.width(180.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Wordmark(24)
                Text("Live · ${vm.role?.title ?: ""}", color = Brand.Slate)
                if (cal == null) Text("No calibration yet.", color = Brand.Orange)
                Button(onClick = onReview, colors = ButtonDefaults.buttonColors(containerColor = Brand.Orange)) { Text("REVIEW") }
                Button(onClick = {
                    val c = capture ?: return@Button
                    if (recording) recorder.stop() else {
                        recording = true
                        recorder.start(c) { recording = false }
                    }
                }, colors = ButtonDefaults.buttonColors(containerColor = if (recording) Brand.Slate else Brand.Teal)) {
                    Text(if (recording) "Stop" else "Record")
                }
                OutlinedButton(onClick = onRecalibrate) { Text("Recalibrate") }
            }
        }
    }
}

/**
 * Runs the frame-difference detector in the region around the crease. A "crossing" is the
 * motion centroid switching sides of the crease line between consecutive frames.
 */
private class CreaseAnalyzer(private val cal: List<NPoint>, private val onCrossing: (CrossingEvent) -> Unit) : ImageAnalysis.Analyzer {
    private val detector = MotionDiffDetector()
    private val rules = RuleEngine()
    private val region = Region(
        (cal.minOf { it.x } - 0.05f).coerceAtLeast(0f), (cal.minOf { it.y } - 0.1f).coerceAtLeast(0f),
        (cal.maxOf { it.x } + 0.05f).coerceAtMost(1f), (cal.maxOf { it.y } + 0.1f).coerceAtMost(1f),
    )
    private var lastSide = 0f
    private var lastFire = 0L
    private val handler = android.os.Handler(android.os.Looper.getMainLooper())

    override fun analyze(image: ImageProxy) {
        try {
            val plane = image.planes[0]
            val w = image.width; val h = image.height
            val buf = plane.buffer; val stride = plane.rowStride
            val luma = ByteArray(w * h)
            for (row in 0 until h) { buf.position(row * stride); buf.get(luma, row * w, w) }
            val d = detector.detect(luma, w, h, region)
            val p = d.location
            if (p != null && d.score > 0.01f) {
                val side = rules.signedSide(p, cal[0], cal[1])
                val now = System.currentTimeMillis()
                if (lastSide != 0f && side * lastSide < 0f && now - lastFire > 4000) {
                    lastFire = now
                    // Placeholder confidence: grows with the amount of motion. Not a trained score.
                    val conf = (0.5f + d.score * 5f).coerceAtMost(0.95f)
                    val ev = CrossingEvent(p, conf, if (d.score > 0.6f) d.score else 0f)
                    handler.post { onCrossing(ev) }
                }
                lastSide = side
            }
        } finally { image.close() }
    }
}

@Composable
fun ReviewScreen(vm: AppViewModel, onBack: () -> Unit) {
    val ctx = LocalContext.current
    val clip = remember { ClipRecorder.latestOnDisk(ctx) }
    val verdict = remember { vm.verdict() }
    val player = remember { ExoPlayer.Builder(ctx).build() }
    var pos by remember { mutableFloatStateOf(0f) }
    var dur by remember { mutableFloatStateOf(1f) }
    var scrubbing by remember { mutableStateOf(false) }

    DisposableEffect(clip) {
        if (clip != null) {
            player.setMediaItem(MediaItem.fromUri(Uri.fromFile(clip)))
            player.playbackParameters = PlaybackParameters(0.25f)
            player.repeatMode = Player.REPEAT_MODE_ONE
            player.prepare(); player.playWhenReady = true
        }
        onDispose { player.release() }
    }
    LaunchedEffect(Unit) {
        while (true) {
            if (!scrubbing) { pos = player.currentPosition.toFloat(); dur = player.duration.coerceAtLeast(1).toFloat() }
            delay(100)
        }
    }

    val color = when (verdict.type) { VerdictType.NO_BALL -> Brand.Orange; VerdictType.FAIR_DELIVERY -> Brand.Teal; VerdictType.UNSURE -> Brand.Slate }
    val title = when (verdict.type) { VerdictType.NO_BALL -> "NO BALL"; VerdictType.FAIR_DELIVERY -> "FAIR DELIVERY"; VerdictType.UNSURE -> "UNSURE" }
    Row(Modifier.fillMaxSize().padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            FrameBox(Modifier.fillMaxWidth()) {
                if (clip != null) AndroidView(modifier = Modifier.fillMaxSize(), factory = { PlayerView(it).apply { this.player = player; useController = false } })
                else Text("No clip recorded yet. Use Record on the Live screen.", color = Color.White, modifier = Modifier.align(Alignment.Center))
            }
            Slider(value = pos.coerceIn(0f, dur), onValueChange = { scrubbing = true; pos = it },
                onValueChangeFinished = { player.seekTo(pos.toLong()); scrubbing = false }, valueRange = 0f..dur)
            Text("Playing at 0.25x", fontSize = 12.sp, color = Brand.Slate)
        }
        Column(Modifier.width(240.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Card(colors = CardDefaults.cardColors(containerColor = color)) {
                Column(Modifier.padding(16.dp)) {
                    Text(title, color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold)
                    Text("Confidence ${(verdict.confidence * 100).toInt()}%", color = Color.White, fontSize = 18.sp)
                    Text(verdict.reason, color = Color.White, fontSize = 14.sp)
                }
            }
            Text("Demo verdict: motion centroid stands in for the foot landing point.", fontSize = 12.sp, color = Brand.Slate)
            OutlinedButton(onClick = onBack) { Text("Back to live") }
        }
    }
}
