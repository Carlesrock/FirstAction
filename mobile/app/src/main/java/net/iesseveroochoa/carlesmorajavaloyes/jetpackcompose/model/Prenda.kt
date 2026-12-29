package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model

import java.util.Locale

/**
 * Here is where we add the properties of the object
 * we are using at the app
 */


data class Prenda(
    val id:Int,
    val nombre:String,
    val usuario_id: Int,
    val categoria: Categorias,
    val colores: Colores,
    val etiquetas: Estilos,



  /*
    val color: String,
    val marca:String,
    val rando_temperatura_id: Int,
    val categoria_id: Int,
    val impermeable: Boolean,
    val estilo: Estilos,
    val material: String,
    val estacion: Stations,
    val foto_prenda: String,*/
)