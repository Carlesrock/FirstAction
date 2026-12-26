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
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

/**
 *
 */
@Composable
fun MainScreen(
    listaPrendas:List<Prenda>,
    onPrendaClick:(Int) -> Unit,
    modifier: Modifier = Modifier
) {
    //Cogemos los datos del usuario Carles
    val users = UserRepository.getAllUsers().first()
    //Cogemos la lista de ropa que tiene el usuario
    val clotheList = ClotheRepository.getAllClothes()
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .padding(10.dp)
            .fillMaxSize()
    ) {

        //Saludo de bienvenida
        Welcoming(users, modifier)
        Spacer(modifier = modifier.height(16.dp))
        //Ahora el espacio del tiempo
        WeatherCard()
        Spacer(modifier = modifier.height(16.dp))
        //Ahora mostramos los outfit de hoy
        OutfitCard(clotheList)
        Spacer(modifier = modifier.height(16.dp))
        //Botón para crear otro outfit
        ButtonChangeOutfit()
    }
}

/**
 *
 */
@Composable
fun Welcoming(
    nombreUser: User,
    modifier: Modifier
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(R.string.titulo_bienvenido, " ${nombreUser.nombre}"),
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = modifier.padding(5.dp)
        )
        UserAvatar(nombreUser.nombre)

    }
}

/**
 *
 */
@Composable
fun UserAvatar(nombre: String) {
    val inicial = nombre
        .trim()
        .firstOrNull()
        ?.uppercase()
        ?: "?"

    Box(
        modifier = Modifier
            .size(50.dp)
            .clip(CircleShape)
            .background(Color(0xFF193D50)),
        //Clickable para ir a la página de profile

        contentAlignment = Alignment.Center
    ) {
        Text(
            text = inicial,
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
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

