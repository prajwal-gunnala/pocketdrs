package com.pocketdrs.demo.camera

import android.content.Context
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.core.resolutionselector.AspectRatioStrategy
import androidx.camera.core.resolutionselector.ResolutionSelector
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.video.Quality
import androidx.camera.video.QualitySelector
import androidx.camera.video.Recorder
import androidx.camera.video.VideoCapture
import androidx.camera.view.PreviewView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat

/** Camera preview; optionally binds ImageAnalysis and VideoCapture. */
@Composable
fun CameraPreview(
    modifier: Modifier = Modifier,
    analyzer: ImageAnalysis.Analyzer? = null,
    onVideoCapture: ((VideoCapture<Recorder>) -> Unit)? = null,
) {
    val context: Context = LocalContext.current
    val owner = LocalLifecycleOwner.current
    val view = remember { PreviewView(context).apply { scaleType = PreviewView.ScaleType.FIT_CENTER } }
    AndroidView(modifier = modifier, factory = { view }, update = {
        val future = ProcessCameraProvider.getInstance(context)
        future.addListener({
            val provider = future.get()
            // Preview and analysis both 16:9, matching the 16:9 FrameBox and Quality.HD video, so a
            // tap at (x, y) in the box is the same normalized point in the analysed frame.
            // (CameraX defaults to 4:3, which pillarboxes the preview and shifts the crease line.)
            val ratio = ResolutionSelector.Builder()
                .setAspectRatioStrategy(AspectRatioStrategy.RATIO_16_9_FALLBACK_AUTO_STRATEGY).build()
            val preview = Preview.Builder().setResolutionSelector(ratio).build().also { it.setSurfaceProvider(view.surfaceProvider) }
            provider.unbindAll()
            val useCases = mutableListOf<androidx.camera.core.UseCase>(preview)
            if (analyzer != null) {
                val ia = ImageAnalysis.Builder()
                    .setResolutionSelector(ratio)
                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST).build()
                ia.setAnalyzer(java.util.concurrent.Executors.newSingleThreadExecutor(), analyzer)
                useCases += ia
            }
            if (onVideoCapture != null) {
                val rec = Recorder.Builder()
                    .setQualitySelector(QualitySelector.from(Quality.HD, androidx.camera.video.FallbackStrategy.lowerQualityOrHigherThan(Quality.SD)))
                    .build()
                val vc = VideoCapture.withOutput(rec)
                useCases += vc
                onVideoCapture(vc)
            }
            try {
                provider.bindToLifecycle(owner, CameraSelector.DEFAULT_BACK_CAMERA, *useCases.toTypedArray())
            } catch (e: Exception) {
                // Some devices cannot bind all three use cases at once; fall back to preview + video.
                provider.unbindAll()
                val fallback = useCases.filter { it !is ImageAnalysis }
                runCatching { provider.bindToLifecycle(owner, CameraSelector.DEFAULT_BACK_CAMERA, *fallback.toTypedArray()) }
            }
        }, ContextCompat.getMainExecutor(context))
    })
}
