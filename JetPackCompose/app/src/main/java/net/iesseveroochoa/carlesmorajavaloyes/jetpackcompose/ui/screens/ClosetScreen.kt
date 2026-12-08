package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens

import android.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.ClotheRepository
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Clothe
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.ClotheCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun ClosetScreen() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        verticalArrangement = Arrangement.Center
    ) {
        //TopAppBar
        Text(
            text = "Todo lo que tienes. Infinitas combinaciones"
        )
        Spacer(modifier = Modifier.height(16.dp))
        //Filtros para filtrar en el armario
        Row() {
            FilterField()
            FilterField()
            FilterField()
            FilterField()
        }
        //La lista de ropa que hay en el armario
        Spacer(modifier = Modifier.height(16.dp))
        ClosetList()
        Spacer(modifier = Modifier.height(16.dp))
        //Botón para crear nuevas prendas
        ButtonAddClothe()

    }


}

/**
 * Se trata de un método que muestra todas las prendas que hay en el
 * armario.A partir del componente ClotheCard.kt vamos a ir añadiendo
 * la ropa dentro de la lista
 */




@Composable
fun ButtonAddClothe(){
    FilledTonalButton(onClick = {},
        modifier = Modifier.fillMaxWidth()){
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text("Añadir una prenda")


        }


    }







}

@Composable
fun ClosetList(modifier: Modifier = Modifier) {

    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier.padding(5.dp)
            .fillMaxWidth()
    ) {
        Text("Tus prendas",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp)

        Text(
            text = "12 Prendas"
        )
    }

    val clothes = ClotheRepository.getAllClothes()
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
         items(clothes) { e ->
            ClotheCard(
                image = e.foto_prenda  ,
                name = e.nombre,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}




/**
 * FilterField son unos filtros que ayudan a encontrar
 * u ordenar un grupo específico de prendas
 */
@Composable
fun FilterField() {
    Card(
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier.padding(5.dp),
            horizontalArrangement = Arrangement.SpaceEvenly

        ) {
            Text("Todo 12")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ClotheScreenPreview() {
    JetPackComposeTheme {
        ClosetScreen()
    }
}