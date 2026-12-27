package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun UbicacionScreen(){
    Text("Hola ")


}



@Preview(showBackground = true)
@Composable
fun UbicacionScreenPreview(){


    JetPackComposeTheme {
        UbicacionScreen()
    }
}