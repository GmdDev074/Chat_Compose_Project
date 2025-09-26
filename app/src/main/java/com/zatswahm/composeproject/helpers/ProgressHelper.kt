package com.zatswahm.composeproject

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import kotlinx.coroutines.delay

object ProgressHelper {
    @Composable
    fun ShowProgress(
        show: Boolean,
        onDismiss: () -> Unit = {},
        durationMillis: Long = 5000,
        modifier: Modifier = Modifier
    ) {
        var isVisible by remember { mutableStateOf(false) }

        LaunchedEffect(show) {
            if (show) {
                isVisible = true
                delay(durationMillis)
                isVisible = false
                onDismiss()
            }
        }

        AnimatedVisibility(
            visible = isVisible,
            enter = fadeIn(animationSpec = tween(durationMillis = 300)),
            exit = fadeOut(animationSpec = tween(durationMillis = 300))
        ) {
            Dialog(
                onDismissRequest = { isVisible = false; onDismiss() }
            ) {
                Box(
                    modifier = modifier
                        .size(200.dp)
                        .background(Color.Black.copy(alpha = 0.5f)),
                    contentAlignment = Alignment.Center
                ) {
                    CustomProgressIndicator()
                }
            }
        }
    }

    @Composable
    private fun CustomProgressIndicator() {
        val infiniteTransition = rememberInfiniteTransition(label = "progressRotation")
        val rotation by infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Restart
            ), label = "rotationAnimation"
        )

        Canvas(modifier = Modifier.size(100.dp)) {
            val radius = size.minDimension / 2
            val center = androidx.compose.ui.geometry.Offset(size.width / 2, size.height / 2)
            val segmentCount = 12
            val segmentAngle = 360f / segmentCount

            for (i in 0 until segmentCount) {
                val startAngle = i * segmentAngle + rotation
                val alpha = (1 - (i.toFloat() / segmentCount)).coerceIn(0f, 1f) // Fade effect
                rotate(startAngle, pivot = center) {
                    drawLine(
                        color = Color.Gray.copy(alpha = alpha),
                        start = center,
                        end = center + androidx.compose.ui.geometry.Offset(0f, -radius * 0.7f),
                        strokeWidth = 4.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
            }
        }
    }
}