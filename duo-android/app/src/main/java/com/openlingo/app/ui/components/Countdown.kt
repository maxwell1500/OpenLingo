package com.openlingo.app.ui.components

import android.os.SystemClock
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import kotlinx.coroutines.delay

/**
 * Shared countdown used by timed tests and Kana Blitz. It pauses while [active] is
 * false or the app leaves the foreground and resumes with the remaining monotonic
 * milliseconds so partial elapsed seconds aren't discarded across pause cycles.
 */
@Composable
internal fun rememberLifecycleCountdown(
    limitSeconds: Int,
    resetKey: Any?,
    active: Boolean,
    onTimeout: () -> Unit,
    onTick: () -> Unit = {},
): Int {
    var remainingMillis by remember(resetKey, limitSeconds) {
        mutableLongStateOf(limitSeconds.coerceAtLeast(0) * 1000L)
    }
    val timeout by rememberUpdatedState(onTimeout)
    val tick by rememberUpdatedState(onTick)
    val lifecycleOwner = LocalLifecycleOwner.current
    var foreground by remember {
        mutableStateOf(lifecycleOwner.lifecycle.currentState.isAtLeast(Lifecycle.State.STARTED))
    }
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START, Lifecycle.Event.ON_RESUME -> foreground = true
                Lifecycle.Event.ON_STOP -> foreground = false
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    val ticking = active && foreground
    LaunchedEffect(resetKey, limitSeconds, ticking) {
        if (!ticking) return@LaunchedEffect
        val startElapsed = SystemClock.elapsedRealtime()
        val startRemaining = remainingMillis
        var completed = false
        try {
            while (remainingMillis > 0L) {
                val millisToNextSecond = ((remainingMillis - 1L) % 1000L) + 1L
                delay(millisToNextSecond)
                val elapsed = SystemClock.elapsedRealtime() - startElapsed
                val nextRemaining = (startRemaining - elapsed).coerceAtLeast(0L)
                val prevSec = ((remainingMillis + 999L) / 1000L).toInt()
                val nextSec = ((nextRemaining + 999L) / 1000L).toInt()
                remainingMillis = nextRemaining
                if (nextSec < prevSec) {
                    tick()
                }
            }
            completed = true
            timeout()
        } finally {
            if (!completed) {
                val elapsed = SystemClock.elapsedRealtime() - startElapsed
                remainingMillis = (startRemaining - elapsed).coerceAtLeast(0L)
            }
        }
    }
    return ((remainingMillis + 999L) / 1000L).toInt()
}
