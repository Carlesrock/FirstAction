package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.ClotheRepository
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.UserRepository
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Prenda
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.User
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.ButtonChangeOutfit
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.OutfitCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.WeatherCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.WeatherData
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.Typography
import okhttp3.internal.notifyAll

/**
 *
 */
@Composable
fun MainScreen(
    listaPrendas:List<Prenda>,
    onPrendaClick:(Int) -> Unit,
    modifier: Modifier = Modifier,
    weather: WeatherData = WeatherData()
) {
    //Cogemos los datos del usuario Carles
    val users = UserRepository.getAllUsers().first()
    //Cogemos la lista de ropa que tiene el usuario
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .padding(10.dp)
            .fillMaxSize()
    ) {

       // Welcoming(users, modifier)
        //Spacer(modifier = modifier.height(16.dp))
        //Ahora el espacio del tiempo
        WeatherCard(weather = weather)
        Spacer(modifier = modifier.height(16.dp))
        //Ahora mostramos los outfit de hoy
        OutfitCard(listaPrendas,
            onPrendaClick= {

            })
        Spacer(modifier = modifier.height(16.dp))
        //Botón para crear otro outfit
       // ButtonChangeOutfit()
    }
}





@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainScreenPreview() {

    JetPackComposeTheme {
        MainScreen(
            listaPrendas = ClotheRepository.getAllClothes(),
            onPrendaClick = {}
        )
    }
}

