package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.ClotheRepository
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.UserRepository
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Prenda
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.CalendarCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.OutfitCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.UbicacionCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.WeatherCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.WeatherData
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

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
    //Estado del scroll
    val scrollState = rememberScrollState()

    //Estado del outfit
    var outfitState by remember { mutableStateOf(false) }



    //Cogemos los datos del usuario Carles
    val users = UserRepository.getAllUsers().first()
    //Cogemos la lista de ropa que tiene el usuario
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .padding(10.dp)
            .fillMaxSize()
            //Hacer Scroll vertical
            .verticalScroll(
                state = scrollState
            )
    ) {
        //En la parte de calendario, horizontal scroll
        CalendarCard()
        //Meto la localización de la persona
        UbicacionCard()
        //Ahora el espacio del tiempo

        WeatherCard(weather = weather)
        Spacer(modifier = modifier.height(16.dp))
        //Ahora mostramos los outfit de hoy
        OutfitCard(listaPrendas,
            onPrendaClick= {

            })
        Spacer(modifier = modifier.height(16.dp))
        //Botón para crear otro outfit lo voy a meter de forma más incognito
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

