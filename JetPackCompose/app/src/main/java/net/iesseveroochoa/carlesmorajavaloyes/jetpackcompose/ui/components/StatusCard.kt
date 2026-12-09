package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun StatusCard(
    tituloPaso: String,
    paso:String,
){
    Column(
        modifier = Modifier.padding(5.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = stringResource(R.string.pasos_screen,paso)
        )
        Text(
            text = stringResource(R.string.paso_tittle,tituloPaso)
        )
        Box(
            modifier=Modifier.fillMaxWidth()
                .height(5.dp)
                .clip(RoundedCornerShape(30.dp))
                .background(Color.Blue)
        ){
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.25f)
                    .fillMaxHeight()
                    .background(Color.Red)
                ){

            }
        }





    }


}

@Preview(showBackground = true)
@Composable
fun StatusCardPreview(){
    JetPackComposeTheme {
        StatusCard("Cuéntanos que prenda es",
            "1",
            )
    }



}