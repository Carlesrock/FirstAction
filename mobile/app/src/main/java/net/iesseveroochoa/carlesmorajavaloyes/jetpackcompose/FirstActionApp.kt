package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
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

    JetPackComposeTheme {
        //Topbar
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        Text(stringResource(TitleFor(backStack.last())))

                    },
                    navigationIcon = {
                        if (backStack.size > 1) {
                            BackButton(onClick = { backStack.removeLastOrNull() })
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
                        MainScreen()
                    }
                    entry<PrendaDetalle> {
                        DetallePrendaScreen()
                    }
                    entry<Armario> {
                        ClosetScreen()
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


@Preview(showBackground = true)
@Composable
fun FirstActionAppPreview() {
    FirstActionApp()
}