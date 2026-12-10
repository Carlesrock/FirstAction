package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.ClosetScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens.MainScreen
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

/**
 * Rutas de navegación de la aplicación.
 *
 * Navigation 3 necesita que cada pantalla sea una clave serializable
 * para poder restaurar la pila de navegación si el proceso se recrea.
 */
@Serializable
object MainRoute : NavKey

@Serializable
object ClosetRoute : NavKey


@Composable
fun FirstActionApp() {
    JetPackComposeTheme {
        val backStack = rememberNavBackStack(MainRoute)

        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            NavDisplay(
                backStack = backStack,
                modifier = Modifier.fillMaxSize(),
                onBack = {
                    if (backStack.size > 1) {
                        backStack.removeAt(backStack.lastIndex)
                    }
                },
                entryProvider = entryProvider {
                    entry<MainRoute> {
                        MainScreen(
                            onOpenCloset = { backStack.add(ClosetRoute) },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }

                    entry<ClosetRoute> {
                        ClosetScreen(
                            onBack = {
                                if (backStack.size > 1) {
                                    backStack.removeAt(backStack.lastIndex)
                                }
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun FirstActionAppPreview() {
    FirstActionApp()
}
