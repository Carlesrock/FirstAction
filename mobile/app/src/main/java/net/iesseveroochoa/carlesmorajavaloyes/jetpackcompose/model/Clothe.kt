package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model

import android.R
import android.media.Image
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color

/**
 * Here is where we add the properties of the object
 * we are using at the app
 */
data class Clothe(
    val id:Int,
    val nombre:String,
    val usuario_id: Int,
    val color: String,
    val marca:String,
    val rando_temperatura_id: Int,
    val categoria_id: Int,
    val impermeable: Boolean,
    val estilo: Styles,
    val material: String,
    val estacion: Stations,
    val foto_prenda: String,
)