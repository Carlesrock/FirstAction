package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.ButtonClothe
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.StatusCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun DataPrendaAdd(){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {
        StatusCard(
            tituloPaso = "Ponle nombre a tu prenda",
            paso = "2"

        )



        Spacer(modifier = Modifier.height(16.dp))
        ButtonClothe()


    }
}


@Composable
fun ReviewClothe(){

    Row(


    ) {
        Image(
            painter = painterResource(R.drawable.cloud_icon),
            contentDescription = "Jersey Ejemplo"
        )
        Column() {
            Text(
                text = "Nombre de la prenda"
            )
            Text(
                text = "Puedes cambiar cualquier dato, pones color ,marca..."
            )

        }
    }


}


@Preview(showBackground = true)
@Composable
fun DataPrendaAddPreview(){

    JetPackComposeTheme {
        DataPrendaAdd()
    }
}