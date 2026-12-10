package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.ClotheRepository
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data.UserRepository
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.User
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.ButtonChangeOutfit
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.OutfitCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components.WeatherCard
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.weatherColor
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Pantalla principal de First Action.
 *
 * La idea del diseño es un "home" de moda cálido y elegante:
 * fondo con degradado, halos de color muy suaves, una cabecera
 * con la fecha y el avatar, y las tarjetas del tiempo y del look
 * separadas por títulos de sección bien definidos.
 */
@Composable
fun MainScreen(
    onOpenCloset: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    // Cogemos los datos del usuario Carles
    val users = UserRepository.getAllUsers().first()
    // Cogemos la lista de ropa que tiene el usuario
    val clotheList = ClotheRepository.getAllClothes()

    Box(
        modifier = modifier
            .fillMaxSize()
            .clipToBounds()
            .background(backgroundBrush())
    ) {
        AmbientGlow()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(top = 16.dp, bottom = 28.dp)
        ) {
            // Cabecera: marca + fecha + avatar
            AppHeader(users, onOpenCloset)
            Spacer(modifier = Modifier.height(28.dp))

            // Saludo de bienvenida
            Welcoming(users)
            Spacer(modifier = Modifier.height(24.dp))

            // Ahora el espacio del tiempo
            WeatherCard()
            Spacer(modifier = Modifier.height(28.dp))

            // Título de la sección del look
            SectionHeader(
                title = stringResource(R.string.titulo_lookHoy),
                subtitle = stringResource(R.string.subtitulo_lookHoy),
                badge = stringResource(R.string.nPrendas, clotheList.size)
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Ahora mostramos los outfit de hoy
            OutfitCard(clotheList)
            Spacer(modifier = Modifier.height(20.dp))

            // Botón para crear otro outfit
            ButtonChangeOutfit()
            Spacer(modifier = Modifier.height(24.dp))

            FooterNote()
        }
    }
}

/**
 * Degradado vertical del fondo. Se adapta al modo claro/oscuro.
 */
@Composable
private fun backgroundBrush(): Brush {
    val dark = isSystemInDarkTheme()
    val top = if (dark) Color(0xFF15100D) else Color(0xFFFBF7F2)
    val middle = if (dark) Color(0xFF1D1612) else Color(0xFFF7EFE7)
    val bottom = if (dark) Color(0xFF271D18) else Color(0xFFF0E3D8)

    return Brush.verticalGradient(listOf(top, middle, bottom))
}

/**
 * Halos difuminados que dan profundidad al fondo sin ensuciar
 * la lectura del contenido.
 */
@Composable
private fun AmbientGlow() {
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary

    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 120.dp, y = (-130).dp)
                .size(300.dp)
                .background(
                    brush = Brush.radialGradient(
                        listOf(primary.copy(alpha = 0.18f), primary.copy(alpha = 0f))
                    ),
                    shape = CircleShape
                )
        )
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .offset(x = (-150).dp, y = 60.dp)
                .size(330.dp)
                .background(
                    brush = Brush.radialGradient(
                        listOf(tertiary.copy(alpha = 0.16f), tertiary.copy(alpha = 0f))
                    ),
                    shape = CircleShape
                )
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 100.dp, y = 130.dp)
                .size(280.dp)
                .background(
                    brush = Brush.radialGradient(
                        listOf(primary.copy(alpha = 0.12f), primary.copy(alpha = 0f))
                    ),
                    shape = CircleShape
                )
        )
    }
}

/**
 * Cabecera superior con el monograma de la app, la fecha de hoy
 * y el avatar del usuario.
 */
@Composable
private fun AppHeader(
    user: User,
    onOpenCloset: () -> Unit
) {
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val softText = MaterialTheme.colorScheme.onSurfaceVariant
    val onGradient = MaterialTheme.colorScheme.onPrimary

    val today = remember { formattedToday() }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .shadow(
                        elevation = 10.dp,
                        shape = RoundedCornerShape(14.dp),
                        ambientColor = primary.copy(alpha = 0.45f),
                        spotColor = primary.copy(alpha = 0.45f)
                    )
                    .clip(RoundedCornerShape(14.dp))
                    .background(Brush.linearGradient(listOf(primary, tertiary))),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "FA",
                    color = onGradient,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "FIRST ACTION",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.2.sp,
                    color = primary
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = today,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = softText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Spacer(modifier = Modifier.width(10.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            ClosetShortcut(onClick = onOpenCloset)
            Spacer(modifier = Modifier.width(10.dp))
            UserAvatar(user.nombre)
        }
    }
}

/**
 * Acceso directo al armario desde la cabecera.
 */
@Composable
private fun ClosetShortcut(onClick: () -> Unit) {
    val primary = MaterialTheme.colorScheme.primary

    Box(
        modifier = Modifier
            .size(46.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f))
            .border(
                width = 1.dp,
                color = primary.copy(alpha = 0.25f),
                shape = CircleShape
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(R.drawable.closet_icon),
            contentDescription = "Abrir armario",
            tint = primary,
            modifier = Modifier.size(22.dp)
        )
    }
}

/**
 * Saludo principal con el nombre del usuario destacado en color.
 */
@Composable
fun Welcoming(
    nombreUser: User,
    modifier: Modifier = Modifier
) {
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val saludo = stringResource(R.string.titulo_bienvenido, "")

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = buildAnnotatedString {
                append(saludo)
                append(" ")
                withStyle(SpanStyle(color = primary)) {
                    append(nombreUser.nombre)
                }
            },
            fontSize = 34.sp,
            lineHeight = 40.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = (-0.8).sp,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "¿Qué te pones hoy?",
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Pequeño detalle decorativo bajo el saludo
        Box(
            modifier = Modifier
                .width(44.dp)
                .height(4.dp)
                .clip(CircleShape)
                .background(Brush.horizontalGradient(listOf(primary, tertiary)))
        )
    }
}

/**
 * Cabecera de sección: título, subtítulo y una "píldora"
 * con información rápida (por ejemplo, número de prendas).
 */
@Composable
private fun SectionHeader(
    title: String,
    subtitle: String,
    badge: String
) {
    val primary = MaterialTheme.colorScheme.primary

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = (-0.3).sp,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(primary.copy(alpha = 0.12f))
                .padding(horizontal = 12.dp, vertical = 7.dp)
        ) {
            Text(
                text = badge,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = primary
            )
        }
    }
}

/**
 * Avatar circular con anillo degradado y la inicial del usuario.
 */
@Composable
fun UserAvatar(nombre: String) {
    val inicial = nombre
        .trim()
        .firstOrNull()
        ?.uppercase()
        ?: "?"

    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary

    Box(
        modifier = Modifier
            .size(54.dp)
            .shadow(
                elevation = 12.dp,
                shape = CircleShape,
                ambientColor = primary.copy(alpha = 0.45f),
                spotColor = primary.copy(alpha = 0.45f)
            )
            .clip(CircleShape)
            .background(Brush.linearGradient(listOf(primary, tertiary)))
            .padding(2.5.dp)
            .clip(CircleShape)
            .background(Brush.linearGradient(listOf(weatherColor, Color(0xFF2C5A72)))),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = inicial,
            color = Color.White,
            fontSize = 21.sp,
            fontWeight = FontWeight.ExtraBold
        )
    }
}

/**
 * Pie de página discreto para cerrar la composición.
 */
@Composable
private fun FooterNote() {
    val softColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.65f)

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .width(18.dp)
                .height(1.dp)
                .background(softColor)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = "Tu estilo, cada día",
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 1.sp,
            color = softColor
        )
        Spacer(modifier = Modifier.width(10.dp))
        Box(
            modifier = Modifier
                .width(18.dp)
                .height(1.dp)
                .background(softColor)
        )
    }
}

/**
 * Fecha actual formateada en español: "Jueves, 10 de diciembre".
 */
private fun formattedToday(): String {
    val locale = Locale.forLanguageTag("es-ES")
    val label = LocalDate.now().format(
        DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM", locale)
    )
    return label.replaceFirstChar { char ->
        if (char.isLowerCase()) char.titlecase(locale) else char.toString()
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainScreenPreview() {
    JetPackComposeTheme {
        MainScreen()
    }
}
