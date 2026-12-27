package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.ClotheRepository
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Prenda
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun OutfitCard(
    prendaList: List<Prenda>,
    onPrendaClick:() -> Unit,
    modifier: Modifier = Modifier
) {

    Card() {
        Column(
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp)
                //clickable
                .clickable(onClick = onPrendaClick)
        ) {
            if(prendaList.isEmpty()){
                //Metemos unas imagenes y además se muestre que esta vacío
            }else{
                //Llamamos 4 veces al componente para crear el este
                ClothePart(prendaList)
                Spacer(modifier = Modifier.height(16.dp))
                ClothePart(prendaList)
                Spacer(modifier = Modifier.height(16.dp))
                ClothePart(prendaList)
                Spacer(modifier = Modifier.height(16.dp))
                ClothePart(prendaList)

            }


        }
    }


}


@Composable
fun ClothePart(
    prendaList: List<Prenda>
) {
    val ropa = prendaList.first()
    Row(
        modifier = Modifier
            .padding(5.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically

    ) {
        AsyncImage(
            model = ropa.foto_prenda,
            contentDescription = ropa.nombre,
            modifier = Modifier.size(50.dp),
            contentScale = ContentScale.Crop
        )
        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.padding(5.dp)
            //modifier = Modifier.fillMaxWidth()
        ) {
            //Nombre Prenda
            Text(
                text = stringResource(R.string.name_clothe,ropa.nombre),
                style = MaterialTheme.typography.titleSmall
            )
            Row() {

                //Marca
                Text(
                    text = stringResource(R.string.marca_name,ropa.marca),
                    style = MaterialTheme.typography.bodyMedium
                )

                //Color
                Text(
                    text = stringResource(R.string.color_name,ropa.color),
                    style = MaterialTheme.typography.bodyMedium,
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
    val clothelist = ClotheRepository.getAllClothes()
    JetPackComposeTheme() {
        OutfitCard(
            prendaList = clothelist,
            onPrendaClick = {}
        )
    }
}