package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose

import androidx.annotation.StringRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import coil3.compose.AsyncImage
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.ConjuntoRepositorio
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.PrendaRepositorio
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.UsuarioRepositorio
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Usuario
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.BackButton
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.PerfilDesplegable
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.Armario
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.CrearPrenda
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.MainOutfit
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.Notificacion
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.Perfil
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.PrendaDetalle
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.TopLevelDestination
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.Ubicacion
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.ClosetScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.CrearPrendaScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.DetallePrendaScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.MainScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.NotificationScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.UbicacionScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun FirstActionApp() {
    val backStack = rememberNavBackStack(MainOutfit)
    val usuarioFirst = UsuarioRepositorio.getAllUsers().first()
    JetPackComposeTheme {

        PerfilDesplegable { menuDrawer ->


            //Topbar
            Scaffold(
                containerColor = Color.Transparent,
                modifier = Modifier.fillMaxSize(),
                topBar = {
                    TopAppBar(
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.LightGray
                        ),
                        title = {
                            if (backStack.last() != MainOutfit) {
                                Text(
                                    stringResource(TitleFor(backStack.last())),
                                    textAlign = TextAlign.Left,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 30.sp
                                )
                            } else {
                                PerfilIcon(
                                    usuario = usuarioFirst,
                                    onProfileClick = menuDrawer
                                    //TODO() Nav Lateral perfil
                                )
                                BienvenidaTexto(
                                    usuario = usuarioFirst,

                                    )
                                NotificacionIcon(
                                    onNotificationClick = {
                                        navigateToTopLevel(backStack, Notificacion)
                                    }
                                )
                            }
                        },
                        navigationIcon = {
                            if (backStack.size > 1) {
                                BackButton(onClick = { backStack.removeLastOrNull() })
                            }
                        },
                        actions = {
                            if (backStack.last() == Armario) {
                                PerfilIcon(
                                    usuario = usuarioFirst,
                                    onProfileClick = menuDrawer
                                )
                            }
                        }

                    )
                },
                bottomBar = {
                    val current =
                        backStack.last { key -> TOP_LEVEL_DESTINATIONS.any { it.key == key } }

                    NavigationBar {
                        TOP_LEVEL_DESTINATIONS.forEach { destination ->
                            NavigationBarItem(
                                selected = destination.key == current,
                                onClick = { navigateToTopLevel(backStack, destination.key) },
                                icon = {
                                    Icon(
                                        painterResource(destination.icon),
                                        contentDescription = null
                                    )
                                },
                                label = { Text(stringResource(destination.label)) }
                            )
                        }
                    }
                }

            ) { innerpadding ->

                NavDisplay(
                    backStack = backStack,
                    onBack = { backStack.removeLastOrNull() },
                    modifier = Modifier.padding(innerpadding),
                    entryProvider = entryProvider {
                        entry<MainOutfit> {
                            MainScreen(//TODO()
                                listaPrendas = PrendaRepositorio.getAllClothes(),
                                onPrendaClick = { e -> backStack.add(PrendaDetalle(e)) }

                            )
                        }
                        entry<PrendaDetalle> {
                            DetallePrendaScreen(//TODO()
                                prendaDetail = PrendaRepositorio.getAllClothes().first(),
                                onPrendaClick = {
                                    navigateToTopLevel(
                                        backStack,
                                        PrendaDetalle(prendaId = it.prendaId)
                                    )
                                }
                            )
                        }
                        entry<Armario> {
                            ClosetScreen(
                            //TODO()
                                usuario = UsuarioRepositorio.getAllUsers().first(),
                                listaPrenda = PrendaRepositorio.getAllClothes(),
                                listaConjunto = ConjuntoRepositorio.getAllOutfits(),

                                )
                        }


                        entry<CrearPrenda> {
                            CrearPrendaScreen()//TODO()
                        }
                        entry<Notificacion> {
                            NotificationScreen()//TODO()
                        }
                        entry<Ubicacion> {
                            UbicacionScreen(
                                //TODO() HABRÁ un POP UP o irá relacionado con el WeatherCard()
                                //Ta raro debería de llamar a un dropdown no a otra pantala
                            )
                        }


                    }

                )
            }
        }
    }
}

/**
 *
 */
@StringRes
private fun TitleFor(key: Any): Int = when (key) {
    is MainOutfit -> R.string.main_tittle
    is Armario -> R.string.armario_tittle
    is Perfil -> R.string.perfil_tittle
    is PrendaDetalle -> R.string.detallePrenda_tittle
    is Notificacion -> R.string.titulo_notificacion
    else -> R.string.app_name
}

/**
 *
 */
private val TOP_LEVEL_DESTINATIONS = listOf(
    TopLevelDestination(MainOutfit, R.string.main_tittle, R.drawable.home_icon),
    TopLevelDestination(CrearPrenda, R.string.crear_prenda, R.drawable.addprenda_icon),
    TopLevelDestination(Armario, R.string.armario_tittle, R.drawable.closet_icon),
)

/**
 *
 */
private fun navigateToTopLevel(backStack: NavBackStack<NavKey>, destination: NavKey) {
    while (backStack.size > 1) backStack.removeLastOrNull() // Volvemos al destino de inicio...
    if (destination != MainOutfit) backStack.add(destination) // ...y ponemos encima el elegido
}


/**
 *
 */
@Composable
fun BienvenidaTexto(
    usuario: Usuario,
    modifier: Modifier = Modifier
) {

    Row(
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .padding(20.dp)
            .fillMaxWidth()

    ) {

        //Texto de bienvenida
        Spacer(modifier = modifier.width(60.dp))
        Text(
            text = stringResource(R.string.titulo_bienvenido, usuario.nombre),
            fontWeight = FontWeight.Bold,
            fontSize = 25.sp
        )
        Spacer(modifier = modifier.width(15.dp))

    }
}

/**
 *
 */
@Composable
fun PerfilIcon(
    usuario: Usuario,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .padding(20.dp)

    ) {
        //Foto de la prenda
        AsyncImage(
            model = usuario.fotoPerfil,
            contentDescription = usuario.nombre,
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(25.dp))
                .clickable(onClick = onProfileClick),
        )
    }
}

/**
 *
 */
@Composable
fun NotificacionIcon(
    onNotificationClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .padding(10.dp)
            .fillMaxWidth()

    ) {
        Spacer(modifier = modifier.weight(1f))
        IconButton(
            onClick = onNotificationClick
        ) {
            Icon(
                painter = painterResource(R.drawable.notifiaction_icon),
                contentDescription = "Notification",

                )
        }
    }

}


@Preview(showBackground = true)
@Composable
fun FirstActionAppPreview() {
    FirstActionApp()
}
