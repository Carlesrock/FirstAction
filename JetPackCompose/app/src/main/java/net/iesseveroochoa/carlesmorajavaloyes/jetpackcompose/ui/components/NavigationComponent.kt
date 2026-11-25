package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import android.text.Layout
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.colorResource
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
    //onItemClick:() -> Unit,
    //seleted:String
){
        Row(
            horizontalArrangement = Arrangement.SpaceAround,
            modifier = modifier
                .fillMaxWidth()
                .background(color = colorResource(R.color.BackgroundColor))
        ) {

            //Primero hago el inicio
            NavItem(
                nombre = stringResource(R.string.nav_inicio),
                icon = painterResource(R.drawable.home_icon),
                //isSelected = seleted == "inicio",
                //onClick = {onItemClick()}
            )

            //Después el armario
            NavItem(
                nombre = stringResource(R.string.nav_armario),
                icon = painterResource(R.drawable.closet_icon),
                //isSelected = seleted == "armario",
                //onClick = {onItemClick()}
            )

            //Después el Perfil
            NavItem(
                nombre = stringResource(R.string.nav_perfil),
                icon = painterResource(R.drawable.profile_icon),
                //isSelected = seleted == "perfil",
                //onClick = {onItemClick()}
            )
        }
}

@Composable
fun NavItem(
    nombre: String,
    icon: Painter,
    //isSelected: Boolean,
    //onClick:()-> Unit
    ){
    Column(
        modifier = Modifier
            //.clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(painter = icon,
            contentDescription = nombre,
            modifier = Modifier.size(40.dp)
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
        //val selected = "inicio"

        NavigationComponent(
            modifier = Modifier,
            //onItemClick = { onItemClick() },
            //seleted = selected
        )
    }
}