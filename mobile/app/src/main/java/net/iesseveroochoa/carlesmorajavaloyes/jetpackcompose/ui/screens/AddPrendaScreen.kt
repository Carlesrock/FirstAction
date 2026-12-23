package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.style.Fill
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.ButtonClothe
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.StatusCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun AddPrendaScreen(
    modifier: Modifier
){
    Column(
        modifier = modifier.padding(5.dp)
    ) {
       StatusCard(
           "Cuéntanos que prenda es",
           "1",
       )
        Spacer(modifier= Modifier.height(16.dp))
        //Para realizar fotos clickables
        Text(
            text = stringResource(R.string.subtitulo_foto)
        )

        ButtonClothe()





    }
}


@Preview(showBackground = true)
@Composable
fun AddPrendaScreenPreview(){
    JetPackComposeTheme {
        AddPrendaScreen(
            modifier = Modifier
        )
    }


}