package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.PrendaRepositorio
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Prenda
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.Typography

@Composable
fun DetallePrendaScreen(
    prendaDetail: Prenda,
    onPrendaClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier.padding(10.dp)
    ) {

        //Favoritos o eliminar
        //Foto de la prenda
        AsyncImage(
            model = prendaDetail.fotoPrenda,
            contentDescription = prendaDetail.nombre,
            modifier = Modifier.size(100.dp)
        )

        //Título de la prenda(va a estar arriba a la izquierda con un box)
        Text(
            text = stringResource(R.string.detallePrenda_tittle, prendaDetail.nombre),
            style = Typography.titleLargeEmphasized,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = modifier.fillMaxWidth()
        )

        //Descripción del prenda
        Text(
            text = stringResource(
                R.string.descripcion_prenda,
                "Esta es la descripción de la prenda "
            ),
            style = Typography.bodySmall,
            fontSize = 21.sp,
            fontWeight = FontWeight.SemiBold
        )

        //Detalles
        Text(text = stringResource(R.string.detallePrenda_tittle))
        //Categoria

        //Color

        //Marca

        //Impermeable

        //material


    }


}


@Preview(showBackground = true)
@Composable
fun DetallePrendaScreenPreview() {
    val prenda = PrendaRepositorio.getAllClothes().first()
    JetPackComposeTheme {
        DetallePrendaScreen(
            prendaDetail = prenda,
            onPrendaClick = {}
        )
    }
}