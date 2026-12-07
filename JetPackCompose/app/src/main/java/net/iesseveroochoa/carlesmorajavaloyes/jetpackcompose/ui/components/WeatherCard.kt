package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun WeatherCard(
){
    Card(

        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),

    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
            ,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column(){

                Text(
                    text = "Elche",
                    //color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp
                )

                Text(
                    text = "20 °C",
                    //color = Color.White,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Soleado · Sensación de 20 °C",
                    //color = Color.White
                )
            }

            Icon(
                painter = painterResource(R.drawable.cloud_icon),
                contentDescription = null,
                //tint = Color(0xFFFFD54F),
                modifier = Modifier.size(90.dp)
            )
        }

        Text(
            text = "Máx 30° C · Min 20 °C",
            modifier = Modifier.padding(16.dp),
            //color = Color.White.copy(alpha = 0.8f)
        )
    }
}



@Preview(showBackground = true)
@Composable
fun WeatherCardPreview(){
    JetPackComposeTheme() {
        WeatherCard()
    }
}