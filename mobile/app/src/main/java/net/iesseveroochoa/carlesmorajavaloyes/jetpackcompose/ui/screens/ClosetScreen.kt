package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.ConjuntoRepositorio
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.PrendaRepositorio
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Conjunto
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Prenda
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.ClotheCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.Typography

@Composable
fun ClosetScreen(
    listaPrenda: List<Prenda>,
    listaConjunto: List<Conjunto>,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    var prendaOconjunto by rememberSaveable() { mutableStateOf(false) } //Falso == prenda
    var prendaABuscar by rememberSaveable() { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(10.dp),
        verticalArrangement = Arrangement.Center
    ) {
        //Creamos un filtro que cambia entre outfits y prendas
        RadioButtonSingleSelection(
            mostrarOutfits = prendaOconjunto,
            onSeleccionar = { prendaOconjunto = it }

        )
        Spacer(modifier = modifier.height(5.dp))
        Row(
            horizontalArrangement = Arrangement.Start,
            modifier = modifier
                .padding(5.dp)
                .horizontalScroll(
                    state = scrollState,
                )
        ) {
            FiltroPrenda(
                listaPrenda = PrendaRepositorio.getAllClothes()
            )
        }
        Spacer(modifier = modifier.height(5.dp))
        //Ahora creamos un row con un Buscador
        Row(
            horizontalArrangement = Arrangement.Start,
            modifier = modifier.padding(5.dp)
        ) {
            TextField(
                value = prendaABuscar,
                onValueChange = {
                    prendaABuscar = it
                },  //TODO() Cambiar método a filtrar por nombre
                label = {
                    Text(stringResource(R.string.buscador))
                },
                singleLine = true
            )
            //Creamos para buscar las prendas o outfits favoritos

            Button(
                onClick = {}
            ) {
                Icon(
                    painter = painterResource(R.drawable.favorite_icon),
                    contentDescription = "Favoritos"

                )
            }
        }

        //Conjunto == True
        //TODO() Ver como variamos los textos entre outfits o prendas
        if (prendaOconjunto) {
            Row(
                horizontalArrangement = Arrangement.Start,
                modifier = modifier.padding(5.dp)
            ) {
                //Título de las prendas o outfits
                Text(
                    text = stringResource(R.string.prenda_o_conjunto, "Tus Outfits")
                )
                Spacer(modifier = modifier.weight(1f))
                Text(
                    text = stringResource(R.string.cant_prenda_o_conjunto, listaConjunto.size)
                )
            }

            //TODO() Mostrar conjuntos








        } else {
            Row(
                horizontalArrangement = Arrangement.Start,
                modifier = modifier.padding(5.dp)
            ) {
                //Título de las prendas o outfits
                Text(
                    text = stringResource(R.string.prenda_o_conjunto, "Tus Prendas")
                )
                Spacer(modifier = modifier.weight(1f))
                Text(
                    text = stringResource(R.string.cant_prenda_o_conjunto, listaPrenda.size)
                )
            }

            //TODO() Mostrar Prendas

        }


        //Ahora mostramos la lista de prendas y conjuntos


        //TopAppBar
        Text(
            text = "Todo lo que tienes. Infinitas combinaciones"
        )
        Spacer(modifier = modifier.height(16.dp))
        //Filtros para filtrar en el armario
        Row() {
            FilterField("Todo 12 ")
            FilterField("Parte de arriba")
            FilterField("Pantalones")
            FilterField("Zapatos")
        }
        //La lista de ropa que hay en el armario
        Spacer(modifier = Modifier.height(16.dp))
        ClosetList()
        Spacer(modifier = Modifier.height(16.dp))
        //Botón para crear nuevas prendas
        ButtonAddClothe()
        Spacer(modifier = Modifier.height(16.dp))

    }


}

@Composable
fun RadioButtonSingleSelection(
    mostrarOutfits: Boolean,
    onSeleccionar: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val radioOptions = listOf("Prendas", "Outfits")
    Row(modifier.selectableGroup()) {
        radioOptions.forEach { text ->
            val isOutfit = text == "Outfits"
            Row(
                Modifier
                    //.fillMaxWidth()
                    .height(56.dp)
                    .selectable(
                        selected = mostrarOutfits == isOutfit,
                        onClick = { onSeleccionar(isOutfit) },
                        role = Role.RadioButton
                    )
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = mostrarOutfits == isOutfit,
                    onClick = null // null recommended for accessibility with screen readers
                )
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(start = 16.dp)
                )
            }
        }
    }
}


//Para que funcione necesito hablar con categorias
/**
 * Por ejemplo si aparece una camiseta, se cree un botón para filtrar
 * por camiseta, si hay calzado que se filtre por calzado
 *
 */

//Creamos los filtros de las prendas
@Composable
fun FiltroPrenda(
    listaPrenda: List<Prenda>,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier.padding(5.dp)
    ) {
        AsyncImage(
            model = listaPrenda.last().fotoPrenda,
            contentDescription = listaPrenda.last().nombre,
            modifier = modifier
                .size(50.dp)
                .aspectRatio(1f)
                .clip(RoundedCornerShape(100.dp)),//TODO() Hacer redondo el filtro
            //TODO() Animaciones o cambiar estilo
        )
        Text(
            //  text = stringResource(R.string.filtro_nombre,listaPrenda.last().categoria)
            text = "Todo",//TODO() Cambiar a StringResource
            style = Typography.labelLarge,
            textAlign = TextAlign.Center

        )


    }


}


/**
 * Se trata de un método que muestra todas las prendas que hay en el
 * armario.A partir del componente ClotheCard.kt vamos a ir añadiendo
 * la ropa dentro de la lista
 */


@Composable
fun ButtonAddClothe() {
    FilledTonalButton(
        onClick = {},
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Añadir una prenda")
        }


    }


}

@Composable
fun ClosetList(modifier: Modifier = Modifier) {

    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
            .padding(5.dp)
            .fillMaxWidth()
    ) {
        Text(
            "Tus prendas",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )

        Text(
            text = "12 Prendas"
        )
    }

    val clothes = PrendaRepositorio.getAllClothes()
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.fillMaxWidth()
            .padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(clothes) { e ->
            ClotheCard(
                image = e.fotoPrenda,
                name = e.nombre,
                onClickPrenda = {},
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}


/**
 * FilterField son unos filtros que ayudan a encontrar
 * u ordenar un grupo específico de prendas
 */
@Composable
fun FilterField(
    nombre: String
) {
    Card(
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier.padding(5.dp),
            horizontalArrangement = Arrangement.SpaceEvenly

        ) {
            Text(
                text = stringResource(R.string.name_filtro, nombre)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ClotheScreenPreview() {
    JetPackComposeTheme {
        ClosetScreen(
            listaPrenda = PrendaRepositorio.getAllClothes(),
            listaConjunto = ConjuntoRepositorio.getAllOutfits()
        )
    }
}