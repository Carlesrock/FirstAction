package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun ClotheCard(
    image: String,
    isFavourite: Boolean,
    onClickFavourite: () -> Unit,
    onClickPrenda: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .width(100.dp)
            .clickable(onClick = onClickPrenda)
    ) {
        Box(modifier = modifier) {
            AsyncImage(
                model = image,
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .fillMaxSize()

            )
            IconButton(
                onClick = onClickFavourite,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.favorite_icon),
                    contentDescription = "Favoritos",
                    tint = if (isFavourite) Color.Red else Color.Black
                )
            }


        }


    }
}


@Preview(showBackground = true)
@Composable
fun ClotheCardPreview() {
    val image =
        "android.resource://net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose/${R.drawable.cloud_icon}"
    val name = "Sample garment"
    JetPackComposeTheme() {
        ClotheCard(
            image = image,
            isFavourite = false,
            onClickFavourite = {},
            onClickPrenda = {}
        )
    }
}
