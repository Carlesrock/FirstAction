package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens

import android.util.Log
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.ConjuntoRepositorio
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.PrendaRepositorio
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.UsuarioRepositorio
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Conjunto
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Prenda
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Usuario
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.ClotheCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.OutfitCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.Typography

@Composable
fun ClosetScreen(
    listaPrenda: List<Prenda>,
    listaConjunto: List<Conjunto>,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    var prendaOconjunto by rememberSaveable() { mutableStateOf(false) } //prenda == false
    var prendaABuscar by rememberSaveable() { mutableStateOf("") }
    var isFavorito by rememberSaveable() {mutableStateOf(false) }
    var categoriaSeleccionada by rememberSaveable { mutableStateOf<String?>(null) }
    //Creo una variable para filtrar por
    val obtenerFavoritos = PrendaRepositorio.obtenerFavoritas(usuarioId = 1)
    
    //Obtener nombres
    var buscar by rememberSaveable() {mutableStateOf("") }

    val categorias = listaPrenda.map { it.categoria.nombre }.distinct()

    val prendas = PrendaRepositorio.getAllClothes()

    //Para el UISTATE de closetScreen
    fun filtrarPorNombre(
        prendas:List<Prenda>,
        buscar:String
    ):List<Prenda>{
        return prendas.filter {
            it.nombre.contains(buscar.trim(), ignoreCase = true)
        }
    }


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
        if (!prendaOconjunto) {
            Row(
                horizontalArrangement = Arrangement.Start,
                modifier = modifier
                    .padding(5.dp)
                    .horizontalScroll(
                        state = scrollState,
                    )
            ) {
                FiltroPrenda(
                    nombreCategoria = null,
                    listaPrenda = listaPrenda,
                    seleccionado = categoriaSeleccionada == null,
                    onClick = { categoriaSeleccionada = null }
                )
                categorias.forEach { categoria ->
                    FiltroPrenda(
                        nombreCategoria = categoria,
                        listaPrenda = listaPrenda,
                        seleccionado = categoriaSeleccionada == categoria,
                        onClick = { categoriaSeleccionada = categoria }
                    )
                }
            }
            Spacer(modifier = modifier.height(5.dp))

        }

        //Ahora creamos un row con un Buscador
        Row(
            horizontalArrangement = Arrangement.Start,
            modifier = modifier.padding(5.dp)
        ) {

            TextField(
                value = buscar,
                onValueChange = {  buscar = it},  //TODO() Cambiar método a filtrar por nombre
                label = {
                    Text(stringResource(R.string.buscador))
                },
                singleLine = true
            )
            //Creamos para buscar las prendas o outfits favoritos

            IconToggleButton(
                checked = isFavorito,
                onCheckedChange = {isFavorito = it}
            ) {
                Log.d("CARLES","$isFavorito")
                Icon(
                    painter = painterResource(R.drawable.favorite_icon),
                    contentDescription = "Favoritos",
                    tint = if (isFavorito) Color.Red else Color.Black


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


        }
        Spacer(modifier = Modifier.height(16.dp))
        ClosetList(
            isElegido = prendaOconjunto,
            textBuscar = buscar,
            categoriaSeleccionada = categoriaSeleccionada,
            onClickFavoriteFilter = isFavorito ,
            onPrendaClick = {
                //TODO() NAVEGACIÓN A PRENDASCREEN
            },
            usuario = UsuarioRepositorio.getAllUsers().first()
        )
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
    nombreCategoria: String?,
    listaPrenda: List<Prenda>,
    seleccionado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val prendaRepresentativa = listaPrenda.firstOrNull {
        nombreCategoria == null || it.categoria.nombre == nombreCategoria
    }
    val nombreMostrar = nombreCategoria ?: "Todo"

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .clickable(onClick = onClick)
            .padding(5.dp)
    ) {
        AsyncImage(
            model = prendaRepresentativa?.fotoPrenda ?: R.drawable.noimage_icon,
            contentDescription = nombreMostrar,
            modifier = modifier
                .size(50.dp)
                .aspectRatio(1f)
                .clip(RoundedCornerShape(100.dp))
        )
        Text(
            text = nombreMostrar,
            style = Typography.labelLarge,
            color = if (seleccionado) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun ClosetList(
    isElegido: Boolean,
    textBuscar:String,
    categoriaSeleccionada: String?,
    onClickFavoriteFilter:Boolean,
    onPrendaClick:() -> Unit,
    usuario: Usuario,
    modifier: Modifier = Modifier
) {
    //prendas

    val clothes = PrendaRepositorio.getAllClothes()
    val favoritosIdsPrendas = rememberSaveable (usuario) {
        mutableStateListOf<Int>().apply {
            addAll(PrendaRepositorio.obtenerFavoritas(usuario.id).map { it.id })
        }
    }

    val prendasAmostrar = if(onClickFavoriteFilter) PrendaRepositorio.obtenerFavoritas(usuarioId = usuario.id)else clothes
    val prendasFiltradas = prendasAmostrar.filter {
        (categoriaSeleccionada == null || it.categoria.nombre == categoriaSeleccionada) &&
                it.nombre.contains(textBuscar.trim(), ignoreCase = true)
    }

    //Conjuntos
    val outfits = ConjuntoRepositorio.getAllOutfits()
    val favoritosIdsConjuntos = rememberSaveable(usuario) {
        mutableStateListOf<Int>().apply {
            addAll(ConjuntoRepositorio.obtenerFavoritos(usuarioId = usuario.id).map { it.id })
        }
    }

    val conjuntosAmostrar = if(onClickFavoriteFilter) ConjuntoRepositorio.obtenerFavoritos(usuarioId = usuario.id) else outfits
    val conjuntosFiltrados = conjuntosAmostrar.filter {
        it.nombre.contains(textBuscar.trim(),ignoreCase = true)
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier
            .fillMaxWidth()
            .padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (isElegido) {
            //TODO() Carda para outfits
            items(conjuntosFiltrados){ e->
                OutfitCard(
                    fotoOutfit = e.fotoConjunto,
                    isFavorito = e.id in favoritosIdsConjuntos,
                    onConjuntoClick = {
                            //TODO() Hay que hacer outfitScreen.kt

                    },
                    onClickFavorite = {
                        Log.d("CARLES","conjunto ${e.id}")
                        val cambiarAFavorita = ConjuntoRepositorio.alternarFavorito(usuarioId = usuario.id, conjuntoId = e.id)
                        Log.d("Carles","${e.id} añadido " )

                        if(cambiarAFavorita) favoritosIdsConjuntos.add(e.id)else favoritosIdsConjuntos.remove(e.id)
                        Log.d("Carles","$favoritosIdsConjuntos")
                    }
                )
            }
        } else {
            items(prendasFiltradas) { e ->//TODO() CREAR ADVERTENCIA DE QUE NO HAY PRENDAS
              /*  if(prendasAmostrar.isEmpty()){
                    Text("No hay prendas ")
                }*/
                ClotheCard(
                    image = e.fotoPrenda,
                    isFavourite = e.id in favoritosIdsPrendas,
                    onClickFavourite = {
                        Log.d("CARLES","${e.id}")
                        val ahoraEsFavorita = PrendaRepositorio.alternarFavorito(usuario.id, e.id)
                        if (ahoraEsFavorita) favoritosIdsPrendas.add(e.id) else favoritosIdsPrendas.remove(e.id)
                    },
                    onClickPrenda = onPrendaClick,
                    modifier = Modifier.fillMaxWidth()
                )
            }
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
