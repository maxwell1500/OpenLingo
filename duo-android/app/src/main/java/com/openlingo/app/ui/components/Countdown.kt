package com.openlingo.app.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.openlingo.app.ui.countdownStep
import kotlinx.coroutines.delay

/**
 * Shared countdown used by timed tests and Kana Blitz. It pauses while [active] is
 * false or the app leaves the foreground and resumes with the remaining time
 * instead of resetting it. It only fires [onTimeout] after the last tick expires.
 */
@Composable
internal fun rememberLifecycleCountdown(
    limitSeconds: Int,
    resetKey: Any?,
    active: Boolean,
    onTimeout: () -> Unit,
    onTick: () -> Unit = {},
): Int {
    var remaining by remember(resetKey, limitSeconds) { mutableIntStateOf(limitSeconds) }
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
        while (remaining > 0) {
            delay(1000)
            remaining = countdownStep(remaining, active = true)
            tick()
        }
        if (remaining <= 0) timeout()
    }
    return remaining
}
