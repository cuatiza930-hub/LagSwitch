package com.anonh4x.lagswitch

import android.os.Handler
import android.os.Looper
import kotlinx.coroutines.delay

object Lag {
    enum class Mode { OFF, FREEZE, GHOST }

    @Volatile var mode: Mode = Mode.OFF
        private set
    @Volatile private var tpEnd = 0L

    fun toggle(m: Mode) {
        tpEnd = 0L
        mode = if (mode == m) Mode.OFF else m
    }

    fun tp(ms: Long = 1500L) {
        tpEnd = System.currentTimeMillis() + ms
        mode = Mode.FREEZE
        Handler(Looper.getMainLooper()).postDelayed({
            if (mode == Mode.FREEZE && System.currentTimeMillis() >= tpEnd) mode = Mode.OFF
        }, ms + 30L)
    }

    suspend fun awaitUp() { while (mode == Mode.FREEZE) delay(8) }
    suspend fun awaitDown() { while (mode == Mode.FREEZE) delay(8) }
}
