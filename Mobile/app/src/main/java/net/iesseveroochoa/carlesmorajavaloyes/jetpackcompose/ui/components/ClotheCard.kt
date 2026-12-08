package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun ClotheCard(
    image: String,
    name: String,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.width(100.dp)) {

        AsyncImage(
            model = image,
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
        )
        Text(
            text = name,
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(8.dp)
        )
    }
}


@Preview(showBackground = true)
@Composable
fun ClotheCardPreview() {
    val image = "android.resource://net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose/${R.drawable.cloud_icon}"
    val name = "Sample garment"
    JetPackComposeTheme() {
        ClotheCard(
            image = image,
            name = name
        )
    }
}