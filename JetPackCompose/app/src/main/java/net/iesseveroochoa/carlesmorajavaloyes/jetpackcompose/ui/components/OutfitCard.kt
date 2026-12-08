package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun OutfitCard() {

    Card() {
        Column(
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp)
                //clickable
        ) {

            //Llamamos 4 veces al componente para crear el este
            ClothePart()
            Spacer(modifier = Modifier.height(16.dp))
            ClothePart()
            Spacer(modifier = Modifier.height(16.dp))
            ClothePart()
            Spacer(modifier = Modifier.height(16.dp))
            ClothePart()

        }
    }


}


@Composable
fun ClothePart() {

    Row(
        modifier = Modifier
            .padding(5.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically

    ) {
        Image(
            painter = painterResource(R.drawable.cloud_icon),

            contentDescription = "Clothe",
            modifier = Modifier.size(60.dp)
        )
        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.padding(5.dp)
            //modifier = Modifier.fillMaxWidth()
        ) {
            //Nombre Prenda
            Text(
                text = "Gorra Ralph"
            )
            Row() {

                //Marca
                Text(
                    text = "Ralph Lauren"
                )

                //Color
                Text(
                    text = "Marrón",
                    textAlign = TextAlign.Right
                )

            }
        }
        Spacer(modifier = Modifier.weight(1f))
        Icon(
            painter = painterResource(R.drawable.arrowinbto),
            contentDescription = "Ir a la prenda",
            modifier = Modifier.padding(10.dp)


        )

    }


}


@Preview(showBackground = true)
@Composable
fun OutfitCardPreview() {
    JetPackComposeTheme() {
        OutfitCard()
    }
}