package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

/** Values that can be filled from the weather API response. */
data class WeatherData(
    val location: String = "Elche",
    val temperatureCelsius: Int = 20,
    val feelsLikeCelsius: Int = 18,
    val maxTemperatureCelsius: Int = 23,
    val minTemperatureCelsius: Int = 15,
    val description: String = "Soleado",
    val condition: WeatherCondition = WeatherCondition.STORMY,
)

enum class WeatherCondition { SUNNY, CLOUDY, RAINY, STORMY, SNOWY }

@Composable
fun WeatherCard(
    weather: WeatherData = WeatherData(),
    modifier: Modifier = Modifier,
) {
    Card(
        shape = RoundedCornerShape(24.dp),
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = weather.condition.skyColors.last()),
    ) {
        Box {
            WeatherBackdrop(weather.condition, Modifier.matchParentSize())
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = weather.location,
                            color = Color.White,
                            style = MaterialTheme.typography.titleSmall,
                            fontSize = 20.sp,
                        )
                        Text(
                            text = "${weather.temperatureCelsius}°C",
                            color = Color.White,
                            fontSize = 50.sp,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleLargeEmphasized,
                        )
                        Text(weather.description, color = Color.White, style = MaterialTheme.typography.bodyLarge)
                        Text(
                            text = "Sensación térmica ${weather.feelsLikeCelsius}°C",
                            color = Color.White.copy(alpha = 0.82f),
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                    WeatherAnimation(weather.condition, Modifier.size(124.dp))
                }
                Row(
                    modifier = Modifier.padding(top = 18.dp),
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                ) {
                    Text("Máx. ${weather.maxTemperatureCelsius}°C", color = Color.White)
                    Text("Mín. ${weather.minTemperatureCelsius}°C", color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun WeatherBackdrop(condition: WeatherCondition, modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "weather backdrop")
    val drift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(24000), RepeatMode.Restart),
        label = "slow cloud drift",
    )
    Canvas(modifier) {
        drawRect(Brush.verticalGradient(condition.skyColors, endY = size.height))

        val lightCenter = Offset(size.width * (0.72f + drift * 0.04f), size.height * 0.32f)
        drawCircle(
            brush = Brush.radialGradient(
                listOf(condition.glowColor.copy(alpha = 0.3f), condition.glowColor.copy(alpha = 0f)),
                center = lightCenter,
                radius = size.width * 0.8f,
            ),
            radius = size.width * 0.8f,
            center = lightCenter,
        )

        when (condition) {
            WeatherCondition.SNOWY -> drawSnowMountains(size.width, size.height)
            WeatherCondition.SUNNY -> drawRollingHills(size.width, size.height, condition.ridgeColor)
            WeatherCondition.CLOUDY -> {
                drawFogBand(size.width, size.height * 0.58f, size.width * 0.44f, Color(0xFFDCE5E8), drift)
                drawFogBand(size.width, size.height * 0.7f, size.width * 0.61f, Color(0xFFC7D3D9), 1f - drift)
                drawRollingHills(size.width, size.height, condition.ridgeColor)
            }
            WeatherCondition.RAINY -> {
                drawRollingHills(size.width, size.height, condition.ridgeColor)
                repeat(22) { index ->
                    val x = size.width * ((index * 0.173f + drift * 0.12f) % 1f)
                    val y = size.height * (0.14f + (index % 7) * 0.12f)
                    drawLine(Color(0xFFB8DBE9).copy(alpha = 0.2f), Offset(x, y), Offset(x - 6f, y + 18f), 1.5f, StrokeCap.Round)
                }
            }
            WeatherCondition.STORMY -> {
                drawRollingHills(size.width, size.height, condition.ridgeColor)
                // Broad sky flash plus a long bolt make the storm unmistakable.
                if (drift in 0.42f..0.53f) {
                    drawRect(Color(0xFFD8D8EE).copy(alpha = 0.16f), size = size)
                    drawLightning(size.width * 0.79f, size.height * 0.19f, size.height * 0.78f, Color(0xFFE9E9FF))
                }
            }
        }

        // A restrained dark wash under the copy keeps the white readings legible over every sky.
        drawRect(
            brush = Brush.horizontalGradient(
                listOf(Color(0xFF071726).copy(alpha = 0.25f), Color.Transparent, Color.Transparent),
                endX = size.width * 0.88f,
            ),
            size = size,
        )
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawSnowMountains(width: Float, height: Float) {
    val base = height * 0.89f
    val back = Path().apply {
        moveTo(width * 0.28f, base)
        lineTo(width * 0.62f, height * 0.35f)
        lineTo(width * 0.94f, base)
        close()
    }
    drawPath(back, Color(0xFF9EBBCB).copy(alpha = 0.76f))
    val backSnow = Path().apply {
        moveTo(width * 0.53f, height * 0.51f)
        lineTo(width * 0.62f, height * 0.35f)
        lineTo(width * 0.73f, height * 0.56f)
        lineTo(width * 0.67f, height * 0.53f)
        lineTo(width * 0.63f, height * 0.59f)
        lineTo(width * 0.59f, height * 0.54f)
        close()
    }
    drawPath(backSnow, Color(0xFFF4FAFC))

    val front = Path().apply {
        moveTo(width * 0.43f, height)
        lineTo(width * 0.79f, height * 0.49f)
        lineTo(width * 1.08f, height)
        close()
    }
    drawPath(front, Color(0xFFD6E5EA))
    val frontSnow = Path().apply {
        moveTo(width * 0.67f, height * 0.67f)
        lineTo(width * 0.79f, height * 0.49f)
        lineTo(width * 0.91f, height * 0.7f)
        lineTo(width * 0.84f, height * 0.67f)
        lineTo(width * 0.8f, height * 0.72f)
        lineTo(width * 0.75f, height * 0.66f)
        close()
    }
    drawPath(frontSnow, Color(0xFFF7FBFC))
    drawOval(Color(0xFF071726).copy(alpha = 0.2f), Offset(width * 0.68f, height * 0.88f), Size(width * 0.25f, height * 0.035f))
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawRollingHills(width: Float, height: Float, color: Color) {
    val far = Path().apply {
        moveTo(0f, height * 0.83f)
        cubicTo(width * 0.2f, height * 0.69f, width * 0.38f, height * 0.89f, width * 0.62f, height * 0.76f)
        cubicTo(width * 0.78f, height * 0.68f, width * 0.9f, height * 0.77f, width, height * 0.7f)
        lineTo(width, height)
        lineTo(0f, height)
        close()
    }
    drawPath(far, color.copy(alpha = 0.54f))
    val near = Path().apply {
        moveTo(0f, height * 0.94f)
        cubicTo(width * 0.23f, height * 0.81f, width * 0.41f, height, width * 0.65f, height * 0.87f)
        cubicTo(width * 0.8f, height * 0.79f, width * 0.91f, height * 0.89f, width, height * 0.82f)
        lineTo(width, height)
        lineTo(0f, height)
        close()
    }
    drawPath(near, color.copy(alpha = 0.78f))
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawFogBand(
    width: Float,
    y: Float,
    bandWidth: Float,
    color: Color,
    progress: Float,
) {
    val left = (progress * width * 0.22f) - bandWidth * 0.2f
    drawOval(
        brush = Brush.horizontalGradient(listOf(Color.Transparent, color.copy(alpha = 0.2f), Color.Transparent)),
        topLeft = Offset(left, y),
        size = Size(bandWidth, size.height * 0.12f),
    )
}

@Composable
private fun WeatherAnimation(condition: WeatherCondition, modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "weather scene")
    val motion by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(9000), RepeatMode.Restart),
        label = "weather motion",
    )
    Canvas(modifier) {
        val unit = size.minDimension / 120f
        val phase = motion * (Math.PI.toFloat() * 2f)
        val sway = kotlin.math.sin(phase).toFloat()
        val sunny = condition == WeatherCondition.SUNNY
        val cloudy = condition == WeatherCondition.CLOUDY

        if (sunny) {
            val center = Offset(size.width * 0.5f, size.height * (0.39f + sway * 0.018f))
            val radius = 23f * unit
            drawCircle(Color(0xFFFFD889).copy(alpha = 0.12f + kotlin.math.abs(sway) * 0.08f), radius * 2.25f, center)
            drawCircle(Brush.radialGradient(listOf(Color(0xFFFFF1C5), Color(0xFFFFC56C)), center, radius), radius, center)
        } else {
            val drift = sway * 9f * unit
            val cloudColor = when (condition) {
                WeatherCondition.STORMY -> Color(0xFF697486)
                WeatherCondition.RAINY -> Color(0xFFB5C9D4)
                else -> Color(0xFFE0E9EC)
            }
            drawCloud(size.width * 0.17f + drift * 0.35f, size.height * 0.38f, 0.68f, Color(0xFFA8BBC7).copy(alpha = 0.68f), unit)
            drawCloud(size.width * 0.07f - drift, size.height * 0.48f, 0.86f, cloudColor, unit)

            when (condition) {
                WeatherCondition.RAINY, WeatherCondition.STORMY -> repeat(if (condition == WeatherCondition.STORMY) 9 else 7) { index ->
                    val x = size.width * (0.24f + index * 0.105f)
                    val y = size.height * 0.59f + ((motion * 170f + index * 21f) % 57f) * unit
                    val color = if (condition == WeatherCondition.STORMY) Color(0xFFC3D5E2) else Color(0xFFB7E4F0)
                    val dropWidth = if (condition == WeatherCondition.STORMY) 2.7f else 2f
                    drawLine(color.copy(alpha = 0.88f), Offset(x, y), Offset(x - 7f * unit, y + 17f * unit), dropWidth * unit, StrokeCap.Round)
                }
                WeatherCondition.SNOWY -> {
                    repeat(7) { index ->
                        val x = size.width * (0.2f + index * 0.18f) + sway * (index % 2 + 1) * 4f * unit
                        val y = size.height * 0.56f + ((motion * 100f + index * 17f) % 62f) * unit
                        drawCircle(Color.White.copy(alpha = 0.82f), (2.6f + index % 3) * unit, Offset(x, y))
                    }
                    drawPenguin(size.width * 0.49f, size.height * 0.61f, unit)
                }
                else -> Unit
            }

            if (condition == WeatherCondition.STORMY && motion % 0.72f < 0.055f) {
                drawLightning(size.width * 0.65f, size.height * 0.48f, size.height * 0.99f, Color(0xFFFFF3C1))
            }
        }

        // A few low contrast mist strokes add depth to overcast skies.
        if (cloudy) {
            repeat(2) { index ->
                val y = size.height * (0.74f + index * 0.09f)
                val shift = sway * 8f * unit
                drawLine(Color.White.copy(alpha = 0.22f), Offset(size.width * 0.12f + shift, y), Offset(size.width * 0.82f + shift, y), 2f * unit, StrokeCap.Round)
            }
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawCloud(
    x: Float,
    y: Float,
    scale: Float,
    color: Color,
    unit: Float,
) {
    val cloud = Path().apply {
        moveTo(x + 12f * unit * scale, y + 39f * unit * scale)
        cubicTo(x + 1f * unit * scale, y + 39f * unit * scale, x - 1f * unit * scale, y + 28f * unit * scale, x + 7f * unit * scale, y + 23f * unit * scale)
        cubicTo(x + 7f * unit * scale, y + 13f * unit * scale, x + 17f * unit * scale, y + 7f * unit * scale, x + 28f * unit * scale, y + 11f * unit * scale)
        cubicTo(x + 34f * unit * scale, y - 2f * unit * scale, x + 54f * unit * scale, y - 3f * unit * scale, x + 61f * unit * scale, y + 12f * unit * scale)
        cubicTo(x + 73f * unit * scale, y + 6f * unit * scale, x + 85f * unit * scale, y + 13f * unit * scale, x + 85f * unit * scale, y + 24f * unit * scale)
        cubicTo(x + 99f * unit * scale, y + 25f * unit * scale, x + 99f * unit * scale, y + 40f * unit * scale, x + 85f * unit * scale, y + 41f * unit * scale)
        lineTo(x + 12f * unit * scale, y + 41f * unit * scale)
        cubicTo(x + 2f * unit * scale, y + 41f * unit * scale, x - 1f * unit * scale, y + 34f * unit * scale, x + 12f * unit * scale, y + 39f * unit * scale)
        close()
    }

    val cloudTop = if (color == Color(0xFF697486)) Color(0xFF8A96A5) else Color(0xFFF8FBFC)
    val cloudBottom = if (color == Color(0xFF697486)) Color(0xFF485462) else color
    val softEdge = if (color == Color(0xFF697486)) Color(0xFFB5C0CB) else Color.White
    drawPath(cloud, softEdge.copy(alpha = 0.12f), style = Stroke(width = 7f * unit * scale, cap = StrokeCap.Round))
    drawPath(
        cloud,
        brush = Brush.verticalGradient(
            colors = listOf(cloudTop.copy(alpha = color.alpha), color, cloudBottom.copy(alpha = color.alpha)),
            startY = y,
            endY = y + 42f * unit * scale,
        ),
    )
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawPenguin(x: Float, y: Float, unit: Float) {
    // Soft shadow, tapered body, ivory belly and tiny warm details keep it grounded in the snow.
    drawOval(Color(0xFF213847).copy(alpha = 0.24f), Offset(x - 18f * unit, y + 48f * unit), Size(38f * unit, 7f * unit))
    drawOval(Color(0xFF17232B), Offset(x - 15f * unit, y + 7f * unit), Size(30f * unit, 46f * unit))
    drawOval(Color(0xFFF4F1E8), Offset(x - 10f * unit, y + 21f * unit), Size(20f * unit, 29f * unit))
    drawOval(Color(0xFF17232B), Offset(x - 13f * unit, y - 4f * unit), Size(26f * unit, 25f * unit))
    drawCircle(Color(0xFFF4F1E8), 4.1f * unit, Offset(x - 5.2f * unit, y + 7f * unit))
    drawCircle(Color(0xFFF4F1E8), 4.1f * unit, Offset(x + 5.2f * unit, y + 7f * unit))
    drawCircle(Color(0xFF15212A), 1.45f * unit, Offset(x - 5.2f * unit, y + 7.3f * unit))
    drawCircle(Color(0xFF15212A), 1.45f * unit, Offset(x + 5.2f * unit, y + 7.3f * unit))
    val beak = Path().apply {
        moveTo(x - 3.2f * unit, y + 11f * unit)
        lineTo(x + 3.2f * unit, y + 11f * unit)
        lineTo(x, y + 15f * unit)
        close()
    }
    drawPath(beak, Color(0xFFDA985B))
    drawOval(Color(0xFFDA985B), Offset(x - 9f * unit, y + 49f * unit), Size(8f * unit, 4f * unit))
    drawOval(Color(0xFFDA985B), Offset(x + 1f * unit, y + 49f * unit), Size(8f * unit, 4f * unit))
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawLightning(x: Float, top: Float, bottom: Float, color: Color) {
    val width = size.width
    val bolt = Path().apply {
        moveTo(x + width * 0.1f, top)
        lineTo(x - width * 0.025f, top + (bottom - top) * 0.3f)
        lineTo(x + width * 0.08f, top + (bottom - top) * 0.3f)
        lineTo(x - width * 0.09f, top + (bottom - top) * 0.67f)
        lineTo(x + width * 0.015f, top + (bottom - top) * 0.67f)
        lineTo(x - width * 0.11f, bottom)
    }
    val center = Offset(x, (top + bottom) / 2f)
    drawCircle(Brush.radialGradient(listOf(color.copy(alpha = 0.34f), Color.Transparent), center, size.height * 0.43f), size.height * 0.43f, center)
    drawPath(bolt, color.copy(alpha = 0.28f), style = Stroke(width = 15f, cap = StrokeCap.Round))
    drawPath(bolt, Color(0xFFFFD35B), style = Stroke(width = 8f, cap = StrokeCap.Round))
    drawPath(bolt, color, style = Stroke(width = 3.5f, cap = StrokeCap.Round))
}

private val WeatherCondition.skyColors: List<Color>
    get() = when (this) {
        WeatherCondition.SUNNY -> listOf(Color(0xFF397E9D), Color(0xFF4F8592), Color(0xFF536B70))
        WeatherCondition.CLOUDY -> listOf(Color(0xFF657D8C), Color(0xFF718590), Color(0xFF596C78))
        WeatherCondition.RAINY -> listOf(Color(0xFF31536B), Color(0xFF3B5D70), Color(0xFF344A5A))
        WeatherCondition.STORMY -> listOf(Color(0xFF292C43), Color(0xFF3A3E55), Color(0xFF292D3C))
        WeatherCondition.SNOWY -> listOf(Color(0xFF8BA9BA), Color(0xFF66869A), Color(0xFF405F73))
    }

private val WeatherCondition.ridgeColor: Color
    get() = when (this) {
        WeatherCondition.SUNNY -> Color(0xFF193D50)
        WeatherCondition.CLOUDY -> Color(0xFF314654)
        WeatherCondition.RAINY -> Color(0xFF1F3545)
        WeatherCondition.STORMY -> Color(0xFF1B1E2D)
        WeatherCondition.SNOWY -> Color(0xFF284557)
    }

private val WeatherCondition.glowColor: Color
    get() = when (this) {
        WeatherCondition.SUNNY -> Color(0xFFFFCC83)
        WeatherCondition.CLOUDY -> Color(0xFFD3DDE1)
        WeatherCondition.RAINY -> Color(0xFF9BC8DA)
        WeatherCondition.STORMY -> Color(0xFFA7A5C5)
        WeatherCondition.SNOWY -> Color(0xFFE9F5FA)
    }

@Preview(showBackground = true)
@Composable
private fun WeatherCardPreview() {
    JetPackComposeTheme { WeatherCard() }
}

@Preview(name = "Paisaje nevado", showBackground = true)
@Composable
private fun SnowyWeatherCardPreview() {
    JetPackComposeTheme {
        WeatherCard(WeatherData(description = "Nevando", condition = WeatherCondition.SNOWY))
    }
}

@Preview(name = "Tormenta", showBackground = true)
@Composable
private fun StormyWeatherCardPreview() {
    JetPackComposeTheme {
        WeatherCard(WeatherData(description = "Tormenta fuerte", condition = WeatherCondition.STORMY))
    }
}
