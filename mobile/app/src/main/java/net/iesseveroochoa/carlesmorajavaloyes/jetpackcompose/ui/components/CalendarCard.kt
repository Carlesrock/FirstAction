package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun CalendarCard(
    modifier: Modifier = Modifier
){
    val scrollState = rememberScrollState()
    Row(
        modifier = modifier.fillMaxWidth()
            .horizontalScroll(
                state = scrollState
            )
    ) {


    }



}


@Preview(showBackground = true)
@Composable
fun CalendarCardPreview(){


    JetPackComposeTheme {
        CalendarCard()
    }
}