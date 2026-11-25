package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import android.text.Layout
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun NavigationComponent(
    modifier: Modifier = Modifier,
    onItemClick:() -> Unit,
    seleted:String
){
    Card() {
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = modifier.padding(10.dp)
        ) {

            //Primero hago el inicio
            NavItem(
                nombre = "Inicio",
                icon = painterResource(R.drawable.ic_launcher_foreground),
                isSelected = seleted == "inicio",
                onClick = {onItemClick()}
            )
            Spacer(modifier = modifier.height(16.dp))
            //Después el armario
            NavItem(
                nombre = stringResource(R.string.nav_armario),
                icon = painterResource(R.drawable.ic_launcher_foreground),
                isSelected = seleted == "armario",
                onClick = {onItemClick()}
            )
            Spacer(modifier = modifier.height(16.dp))
            //Después el Perfil
            NavItem(
                nombre = stringResource(R.string.nav_perfil),
                icon = painterResource(R.drawable.ic_launcher_foreground),
                isSelected = seleted == "perfil",
                onClick = {onItemClick()}
            )




        }

    }




}

@Composable
fun NavItem(
    nombre: String,
    icon: Painter,
    isSelected: Boolean,
    onClick:()-> Unit
    ){


    Column(
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(painter = icon,
            contentDescription = nombre,

        )
        Text(
            text = nombre,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )

    }

}


@Preview(showBackground = true)
@Composable
fun NavigationComponentPreview(){
    JetPackComposeTheme {
        val selected = "inicio"
        fun onItemClick(): Unit{

        }
        NavigationComponent(
            modifier = Modifier,
            onItemClick = { onItemClick() },
            seleted = selected
        )
    }
}