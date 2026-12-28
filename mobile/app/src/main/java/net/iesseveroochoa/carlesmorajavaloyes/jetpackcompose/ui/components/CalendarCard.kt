package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import android.widget.CalendarView
import android.widget.TextView
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme


/**
 * Método que crea un calendario dinámico que permite moverte por diferentes
 * fechas y crear outfits para ese día o acreditar outfits para ese día
 */
@Composable
fun CalendarCard(

    onClickDay:() -> Unit,
    modifier: Modifier = Modifier
){
    var dateTV: TextView
    var calendarView: CalendarView
    val scrollState = rememberScrollState()




}

@Composable
fun CalendarDayItem(
    diaName: Char,
    diaNumber: Int,
    modifier: Modifier = Modifier
){
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxHeight()
    ) {

        //Letra del dia de la semana
        Text(
            text = stringResource(R.string.dia_letra,diaName)

        )

        //Número del més
        Text(
            text = stringResource(R.string.dia_numero,diaNumber)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CalendarCardPreview(){


    JetPackComposeTheme {
        CalendarCard(
            onClickDay = {}
        )
    }
}