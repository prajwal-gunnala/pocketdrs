package com.pocketdrs.demo.audio

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.speech.tts.TextToSpeech
import java.util.Locale

/** Whistle (ToneGenerator beep) plus spoken call (TextToSpeech). */
class CallAnnouncer(context: Context) {
    private var ready = false
    private val tts: TextToSpeech = TextToSpeech(context.applicationContext) { status ->
        if (status == TextToSpeech.SUCCESS) { tts.language = Locale.US; ready = true }
    }
    private val tone: ToneGenerator? = try { ToneGenerator(AudioManager.STREAM_MUSIC, 90) } catch (e: RuntimeException) { null }

    fun whistle() { tone?.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 400) }

    fun speak(text: String) {
        if (ready) tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "call")
    }

    fun announce(text: String) { whistle(); speak(text) }

    fun release() { tts.shutdown(); tone?.release() }
}
