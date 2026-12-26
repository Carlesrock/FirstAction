package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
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
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.ClotheRepository
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.UserRepository
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.User
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.Armario
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.MainOutfit
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.Perfil
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.PrendaDetalle
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.BackButton
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.navigation.TopLevelDestination
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.ClosetScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.DetallePrendaScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.MainScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.ProfileScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun FirstActionApp() {
    val backStack = rememberNavBackStack(MainOutfit)
    val usuarioFirst = UserRepository.getAllUsers().first()
    JetPackComposeTheme {
        //Topbar
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        Text(stringResource(TitleFor(backStack.last())),
                            textAlign = TextAlign.Left,
                            fontWeight = FontWeight.Bold,
                            fontSize = 30.sp)

                    },
                    navigationIcon = {
                        if (backStack.size > 1) {
                            BackButton(onClick = { backStack.removeLastOrNull() })
                        }
                    },
                    actions = {
                        if(backStack.last()== MainOutfit){
                            UserAvatar(
                                nombreUser = usuarioFirst.nombre,
                                onProfileClick = {
                                    navigateToTopLevel(backStack, Perfil)
                                }
                            )

                        }
                    }
                )
            },
            bottomBar = {
                val current = backStack.last { key -> TOP_LEVEL_DESTINATIONS.any { it.key == key } }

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
                        MainScreen(
                            listaPrendas = ClotheRepository.getAllClothes(),
                            onPrendaClick = { e -> backStack.add(PrendaDetalle(e)) }
                           
                        )
                    }
                    entry<PrendaDetalle> {
                        DetallePrendaScreen(
                            prendaDetail = ClotheRepository.getAllClothes().first(),
                            onPrendaClick = {}
                        )
                    }
                    entry<Armario> {
                        ClosetScreen(

                        )
                    }
                    entry<Perfil> {
                        ProfileScreen()
                    }
                }

            )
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
    else -> R.string.app_name
}

/**
 *
 */
private val TOP_LEVEL_DESTINATIONS = listOf(
    TopLevelDestination(MainOutfit, R.string.main_tittle, R.drawable.home_icon),
    TopLevelDestination(Armario, R.string.armario_tittle, R.drawable.closet_icon),
    TopLevelDestination(Perfil, R.string.perfil_tittle, R.drawable.profile_icon)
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
fun UserAvatar(nombreUser: String,
               onProfileClick:()-> Unit) {

    val inicial = nombreUser
        .trim()
        .firstOrNull()
        ?.uppercase()
        ?: "?"

    Box(
        modifier = Modifier
            .size(50.dp)
            .clip(CircleShape)
            .background(Color(0xFF193D50))
            .clickable(onClick =onProfileClick ),

        contentAlignment = Alignment.Center
    ) {
        Text(
            text = inicial,
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
    }
}


@Preview(showBackground = true)
@Composable
fun FirstActionAppPreview() {
    FirstActionApp()
}