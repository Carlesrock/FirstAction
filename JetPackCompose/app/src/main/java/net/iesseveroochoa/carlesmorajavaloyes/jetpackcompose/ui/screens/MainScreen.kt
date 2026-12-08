package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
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
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.ClotheRepository
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Clothe
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.ButtonChangeOutfit
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.OutfitCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.WeatherCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.backgroundColor

@Composable
fun MainScreen(

    modifier: Modifier = Modifier
){

    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier.padding(10.dp)
            .fillMaxSize()


    ) {
        //Saludo de bienvenida
        Welcoming(modifier)
        Spacer(modifier = modifier.height(16.dp))
        //Ahora el espacio del tiempo
        WeatherCard()
        Spacer(modifier = modifier.height(16.dp))
        //Ahora mostramos los outfit de hoy
        OutfitCard()
        Spacer(modifier = modifier.height(16.dp))
        //Botón para crear otro outfit
        ButtonChangeOutfit()
    }


}


@Composable
fun Welcoming(
    modifier: Modifier
){
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(R.string.titulo_bienvenido," Carles"),
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = modifier.padding(5.dp)
        )

        Icon(
            painter = painterResource(R.drawable.profile_icon),
            contentDescription ="Account",
            modifier.size(50.dp)

        )
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainScreenPreview(){

    JetPackComposeTheme {
        MainScreen(

        )
    }
}

