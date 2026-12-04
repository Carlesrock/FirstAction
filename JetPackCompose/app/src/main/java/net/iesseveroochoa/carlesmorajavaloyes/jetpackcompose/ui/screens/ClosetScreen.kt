package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun ClosetScreen(){
    Column(
        verticalArrangement = Arrangement.Center
    ) {
        Text(stringResource(R.string.titulo_armario))
        Text(
            text = stringResource(R.string.subTitle_closet)
        )
        //Ahora los filtros
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {



        }

        Row() {
            Text(
                text = stringResource(R.string.title_closet_clothes),
                fontWeight = FontWeight.Bold
            )

            Text(
                text = (stringResource(R.string.n_clothes,10))
            )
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