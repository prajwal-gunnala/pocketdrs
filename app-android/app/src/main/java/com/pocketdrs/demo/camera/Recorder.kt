package com.pocketdrs.demo.camera

import android.content.Context
import androidx.camera.video.FileOutputOptions
import androidx.camera.video.Recording
import androidx.camera.video.VideoCapture
import androidx.camera.video.Recorder
import androidx.camera.video.VideoRecordEvent
import androidx.core.content.ContextCompat
import java.io.File

/** Records short clips to app-private storage; the last clip path is kept in [lastClip]. */
class ClipRecorder(private val context: Context) {
    private var recording: Recording? = null
    val isRecording get() = recording != null

    fun start(capture: VideoCapture<Recorder>, onFinished: (File?) -> Unit) {
        val dir = File(context.filesDir, "clips").apply { mkdirs() }
        val file = File(dir, "clip_${System.currentTimeMillis()}.mp4")
        recording = capture.output.prepareRecording(context, FileOutputOptions.Builder(file).build())
            .start(ContextCompat.getMainExecutor(context)) { ev ->
                if (ev is VideoRecordEvent.Finalize) {
                    recording = null
                    if (!ev.hasError()) { lastClip = file; onFinished(file) } else onFinished(null)
                }
            }
    }

    fun stop() { recording?.stop() }

    companion object {
        @Volatile var lastClip: File? = null
        fun latestOnDisk(context: Context): File? =
            lastClip ?: File(context.filesDir, "clips").listFiles()?.maxByOrNull { it.lastModified() }
    }
}
