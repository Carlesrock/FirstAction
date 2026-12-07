package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun ButtonChangeOutfit() {
    FilledTonalButton(onClick = { },
        modifier = Modifier.fillMaxWidth())
    {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween

        ) {
            Text(
                text = "Descubrir más combianciones")

            Icon(
                painter = painterResource(R.drawable.arrowinbto),
                contentDescription = null,
            )

        }


    }


}


@Preview(showBackground = true)
@Composable
fun ButtonChangeOutfitPreview() {
    JetPackComposeTheme {
        ButtonChangeOutfit()
    }


}