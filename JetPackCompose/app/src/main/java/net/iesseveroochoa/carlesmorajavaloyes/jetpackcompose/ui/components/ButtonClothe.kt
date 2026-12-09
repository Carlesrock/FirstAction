package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun ButtonClothe(){
    Button(onClick ={},
        modifier = Modifier.fillMaxWidth()) {
        Text(
            text = stringResource(R.string.button_continuar)
        )



    }
}

@Preview(showBackground = true)
@Composable
fun ButtonClothePreview(){


    JetPackComposeTheme {
        ButtonClothe()




    }
}