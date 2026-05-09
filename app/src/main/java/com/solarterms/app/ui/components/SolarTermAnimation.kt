package com.solarterms.app.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.solarterms.app.data.Season
import com.solarterms.app.data.SolarTerm
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun SolarTermAnimation(
    solarTerm: SolarTerm,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "solarTermAnimation")
    
    val animationValues = when (solarTerm.season) {
        Season.SPRING -> SpringAnimation(infiniteTransition, solarTerm.primaryColor)
        Season.SUMMER -> SummerAnimation(infiniteTransition, solarTerm.primaryColor)
        Season.AUTUMN -> AutumnAnimation(infiniteTransition, solarTerm.primaryColor)
        Season.WINTER -> WinterAnimation(infiniteTransition, solarTerm.primaryColor)
    }

    Canvas(modifier = modifier.fillMaxWidth().height(150.dp)) {
        val centerX = size.width / 2
        val centerY = size.height / 2

        animationValues.forEachIndexed { index, value ->
            val phase = (value / 360f) * 2 * Math.PI
            val radius = 40.dp.toPx() + index * 15.dp.toPx()
            val x = centerX + (radius * cos(phase)).toFloat()
            val y = centerY + (radius * sin(phase)).toFloat()
            
            drawCircle(
                color = solarTerm.primaryColor.copy(alpha = 0.6f - index * 0.1f),
                radius = (20 - index * 3).dp.toPx(),
                center = Offset(x, y)
            )
        }
    }
}

private fun SpringAnimation(
    infiniteTransition: InfiniteTransition,
    color: Color
): List<Float> {
    return listOf(
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(4000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "spring1"
        ).value,
        infiniteTransition.animateFloat(
            initialValue = 180f,
            targetValue = 540f,
            animationSpec = infiniteRepeatable(
                animation = tween(3500, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "spring2"
        ).value,
        infiniteTransition.animateFloat(
            initialValue = 90f,
            targetValue = 450f,
            animationSpec = infiniteRepeatable(
                animation = tween(3000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "spring3"
        ).value
    )
}

private fun SummerAnimation(
    infiniteTransition: InfiniteTransition,
    color: Color
): List<Float> {
    return listOf(
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(3000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "summer1"
        ).value,
        infiniteTransition.animateFloat(
            initialValue = 120f,
            targetValue = 480f,
            animationSpec = infiniteRepeatable(
                animation = tween(2500, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "summer2"
        ).value,
        infiniteTransition.animateFloat(
            initialValue = 240f,
            targetValue = 600f,
            animationSpec = infiniteRepeatable(
                animation = tween(2000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "summer3"
        ).value
    )
}

private fun AutumnAnimation(
    infiniteTransition: InfiniteTransition,
    color: Color
): List<Float> {
    return listOf(
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(5000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "autumn1"
        ).value,
        infiniteTransition.animateFloat(
            initialValue = 90f,
            targetValue = 450f,
            animationSpec = infiniteRepeatable(
                animation = tween(4500, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "autumn2"
        ).value,
        infiniteTransition.animateFloat(
            initialValue = 180f,
            targetValue = 540f,
            animationSpec = infiniteRepeatable(
                animation = tween(4000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "autumn3"
        ).value
    )
}

private fun WinterAnimation(
    infiniteTransition: InfiniteTransition,
    color: Color
): List<Float> {
    return listOf(
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(6000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "winter1"
        ).value,
        infiniteTransition.animateFloat(
            initialValue = 60f,
            targetValue = 420f,
            animationSpec = infiniteRepeatable(
                animation = tween(5500, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "winter2"
        ).value,
        infiniteTransition.animateFloat(
            initialValue = 120f,
            targetValue = 480f,
            animationSpec = infiniteRepeatable(
                animation = tween(5000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "winter3"
        ).value
    )
}
