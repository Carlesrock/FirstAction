package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun ClotheCardInto(
    @DrawableRes image: Int,
    @StringRes name: Int,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.width(500.dp)) {
        Image(
            painter = painterResource(image),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
        )
        Row() {

            //Aqui dentro val el nombre del y la marca y color
            Column() {
                Text(
                    text = "NombrePrenda",
                    fontWeight = FontWeight.Bold,

                    )
                Text(
                    text = "Marca",

                    )
                Text(
                    text = "Color"
                )
            }

            //Aqui va el icon para ir hacia atrás
            Icon(
               painter = painterResource(R.drawable.arrowinbto),
                contentDescription = "Volver"
            )






        }
        Text(
            text = stringResource(name),
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(8.dp)
        )
    }
}


@Preview(showBackground = true)
@Composable
fun ClotheCardIntroPreview() {
    val imagen = R.drawable.home_icon
    val name = R.string.nav_perfil
    JetPackComposeTheme() {
        ClotheCardInto(
            image = imagen,
            name = name
        )
    }
}