package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.weatherColor
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.weatherTextColor

@Composable
fun WeatherCard(
    modifier: Modifier = Modifier
) {
    val textColor = weatherTextColor

    Card(
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = weatherColor),
        modifier = modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(weatherColor, Color(0xFF2C5A72))
                    )
                )
        ) {
            // Halo decorativo dentro de la tarjeta
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 50.dp, y = (-60).dp)
                    .size(190.dp)
                    .background(
                        brush = Brush.radialGradient(
                            listOf(textColor.copy(alpha = 0.10f), textColor.copy(alpha = 0f))
                        ),
                        shape = CircleShape
                    )
            )

            Column(modifier = Modifier.padding(22.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.weather_location, "Elche"),
                            color = textColor.copy(alpha = 0.85f),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 1.4.sp
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = stringResource(R.string.temperature_rigthNow, "20"),
                            color = textColor,
                            fontSize = 54.sp,
                            lineHeight = 58.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = (-1).sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${stringResource(R.string.type_weather, "Soleado")} · ${
                                stringResource(R.string.sensation_temp, "Sensación de 18 ºC")
                            }",
                            color = textColor.copy(alpha = 0.82f),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(88.dp)
                            .clip(CircleShape)
                            .background(textColor.copy(alpha = 0.10f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.cloud_icon),
                            contentDescription = null,
                            tint = textColor,
                            modifier = Modifier.size(54.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    WeatherPill(
                        text = stringResource(R.string.max_temp, "20"),
                        color = textColor
                    )
                    WeatherPill(
                        text = stringResource(R.string.min_temp, "15"),
                        color = textColor
                    )
                }
            }
        }
    }
}

@Composable
private fun WeatherPill(
    text: String,
    color: Color
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(color.copy(alpha = 0.12f))
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(
            text = text,
            color = color,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}


@Preview(showBackground = true)
@Composable
fun WeatherCardPreview() {
    JetPackComposeTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            WeatherCard()
        }
    }
}
