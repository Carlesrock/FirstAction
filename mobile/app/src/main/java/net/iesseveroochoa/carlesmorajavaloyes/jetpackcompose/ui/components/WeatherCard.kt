package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.colorText
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.weatherColor
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.weatherTextColor

@Composable
fun WeatherCard(
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor =weatherColor // azul oscuro
        )
        
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column(
            ) {
                Text(
                    text = stringResource(R.string.weather_location, "Elche"),
                    color = weatherTextColor,
                    style = MaterialTheme.typography.titleSmall,
                    fontSize = 20.sp,
                )

                Text(
                    text = stringResource(R.string.temperature_rigthNow, "20"),
                    color = weatherTextColor,

                    fontSize = 50.sp,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleLargeEmphasized
                )

                Row() {
                    Text(
                        text = stringResource(R.string.type_weather, "Soleado "),
                        color = weatherTextColor,


                    )
                    Text(
                        text = stringResource(R.string.sensation_temp, " - Sensación de 18 ºC"),
                        color = weatherTextColor,



                    )

                }


            }

            Icon(
                painter = painterResource(R.drawable.cloud_icon),
                contentDescription = null,
                tint = weatherTextColor,

                modifier = Modifier.size(90.dp)
            )
        }
        Row() {
            Text(
                text = stringResource(R.string.max_temp, "20"),
                color = weatherTextColor,

                fontSize = 20.sp,
                //fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(16.dp),
            )

            Text(
                text = stringResource(R.string.min_temp, "15"),
                color = weatherTextColor,

                fontSize = 20.sp,
                //fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(16.dp),

            )

        }

    }
}


@Preview(showBackground = true)
@Composable
fun WeatherCardPreview() {
    JetPackComposeTheme() {
        WeatherCard()
    }
}