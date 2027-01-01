package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import kotlinx.coroutines.launch
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.UsuarioRepositorio

/** Iconos vectoriales locales para el drawer. No requieren material-icons-extended. */
private object AppIcons {
    val Menu: ImageVector = createIcon(
        "Menu",
        "M3 18h18v-2H3v2zm0-5h18v-2H3v2zm0-7v2h18V6H3z"
    )

    val Settings: ImageVector = createIcon(
        "Settings",
        "M19.14 12.94c.04-.31.06-.63.06-.94s-.02-.63-.07-.94l2.03-1.58a.5.5 0 0 0 .12-.64l-1.92-3.32a.5.5 0 0 0-.61-.22l-2.39.96a7.1 7.1 0 0 0-1.63-.94l-.36-2.54A.49.49 0 0 0 13.88 2h-3.76a.49.49 0 0 0-.49.42L9.27 4.96c-.59.23-1.14.55-1.63.94l-2.39-.96a.5.5 0 0 0-.61.22L2.72 8.48a.5.5 0 0 0 .12.64l2.02 1.58a6.1 6.1 0 0 0 0 1.88l-2.02 1.58a.5.5 0 0 0-.12.64l1.92 3.32c.12.21.37.3.61.22l2.39-.96c.49.39 1.04.71 1.63.94l.36 2.54c.04.24.25.42.49.42h3.76c.24 0 .45-.18.49-.42l.36-2.54c.59-.23 1.14-.55 1.63-.94l2.39.96c.24.09.49 0 .61-.22l1.92-3.32a.5.5 0 0 0-.12-.64l-2.02-1.58zM12 15.5a3.5 3.5 0 1 1 0-7 3.5 3.5 0 0 1 0 7z"
    )

    val Help: ImageVector = createIcon(
        "Help",
        "M12 2a10 10 0 1 0 0 20 10 10 0 0 0 0-20zm1 17h-2v-2h2v2zm2.07-7.75-.9.92C13.45 12.9 13 13.5 13 15h-2v-.5c0-1.1.45-2.1 1.17-2.83l1.24-1.26A2 2 0 1 0 10 9H8a4 4 0 1 1 7.07 2.25z"
    )

    val Logout: ImageVector = createIcon(
        "Logout",
        "M4 3h8v2H5v14h7v2H4c-.55 0-1-.45-1-1V4c0-.55.45-1 1-1zm10 4 7 5-7 5v-3H9v-4h5V7z",
        color = Color(0xFFD32F2F)
    )

    private fun createIcon(
        name: String,
        pathData: String,
        color: Color = Color.Black
    ): ImageVector =
        ImageVector.Builder(
            name = name,
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            addPath(
                pathData = PathParser().parsePathString(pathData).toNodes(),
                fill = SolidColor(color)
            )
        }.build()
}

@Composable
fun PerfilDesplegable(
    content: @Composable (abrirDrawer: () -> Unit) -> Unit,
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val abrirDrawer: () -> Unit = {
        scope.launch { drawerState.open() }
    }

    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet() {
                Column(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Spacer(Modifier.height(12.dp))
                        //Foto de la prenda
                        AsyncImage(
                            model = UsuarioRepositorio.getAllUsers().first().fotoPerfil,
                            contentDescription =UsuarioRepositorio.getAllUsers().first().nombre,
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(25.dp))

                        )
                        Text(
                            text = stringResource(R.string.titulo_perfil, UsuarioRepositorio.getAllUsers().first().nombre),
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.titleLarge
                        )

                    }

                    HorizontalDivider()
                    Text(
                        "Section 1",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleMedium
                    )
                    NavigationDrawerItem(
                        label = { Text("Item 1") },
                        selected = false,
                        onClick = { /* Handle click */ }
                    )
                    NavigationDrawerItem(
                        label = { Text("Item 2") },
                        selected = false,
                        onClick = { /* Handle click */ }
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    Text(
                        "Section 2",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleMedium
                    )
                    NavigationDrawerItem(
                        label = { Text(text = stringResource(R.string.ajustes)) },//TODO() Cambiar a StringResource
                        selected = false,
                        icon = {
                            Icon(
                                painter = rememberVectorPainter(AppIcons.Settings),
                                contentDescription = null
                            )
                        },
                      //  badge = { Text("20") }, // Placeholder
                        onClick = { /* Handle click */ }//TODO() CREAR PANTALLA CON AJUSTES
                    )
                    NavigationDrawerItem(
                        label = { Text(text = stringResource(R.string.ayuda_feedback)) },
                        selected = false,
                        icon = {
                            Icon(
                                painter = rememberVectorPainter(AppIcons.Help),
                                contentDescription = null
                            )
                        },
                        onClick = { /* Handle click */ }//TODO() CREAR PANTALLA CON LA AYUDA
                    )
                    Spacer(Modifier.height(12.dp))

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                    //Creamos el cerrarSesión
                    NavigationDrawerItem(
                        label = {Text(text = stringResource(R.string.cerrar_session))},
                        selected = false,
                        icon = {
                            Icon(
                                painter = rememberVectorPainter(AppIcons.Logout),
                                contentDescription = null,
                                tint = Color.Unspecified
                            )
                        },
                        onClick = {}//TODO() CREAR Método para Cerrar Sesión
                    )



                }
            }
        },
        drawerState = drawerState
    ) {
        content(abrirDrawer)
    }
}


@Preview(showBackground = true)
@Composable
fun PerfilDesplegablePreview() {
    PerfilDesplegable { _ ->
        Text("Contenido")
    }
}
