package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.MainScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun FirstActionApp(){
    JetPackComposeTheme {
        Scaffold { innerpadding ->
            MainScreen(modifier = Modifier.padding(innerpadding))
        }
    }
}



@Preview(showBackground = true)
@Composable
fun FirstActionAppPreview(){
    JetPackComposeTheme {
        MainScreen()
    }
}