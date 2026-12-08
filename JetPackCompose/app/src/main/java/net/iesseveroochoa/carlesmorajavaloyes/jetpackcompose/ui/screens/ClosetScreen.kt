package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.ClotheRepository
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.ClotheCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme
import java.nio.file.WatchEvent
import java.util.logging.Filter

@Composable
fun ClosetScreen(){
    Column(
        modifier = Modifier.fillMaxWidth(),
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






    }



}

/**
 * Se trata de un método que muestra todas las prendas que hay en el
 * armario.A partir del componente ClotheCard.kt vamos a ir añadiendo
 * la ropa dentro de la lista
 */
@Composable
fun ClosetList(){
    ClotheRepository.getAllClothes().forEach { e->
        ClotheCard(
            image = e.foto_prenda,
            name = e.nombre,
            modifier = Modifier,
            )
    }
}


@Composable
fun FilterField(){
    Card(
        shape = RoundedCornerShape(20.dp)
    ) {
        Row() {
            Text("Todo 12")
        }
    }
}




@Preview(showBackground = true)
@Composable
fun ClotheScreenPreview(){
    JetPackComposeTheme() {
        ClosetScreen()
    }
}