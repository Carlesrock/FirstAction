package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model

import java.time.LocalDate

/**
 * Here is where we add the properties of the object
 * we are using at the app
 */


data class Prenda(
    val id:Int,
    val fotoPrenda:String,
    val nombre:String,
    val usuarioId: Int,
    val categoria: Categorias,
    val color: Color,
    val etiqueta: Etiqueta,
    val marca: Marca,
    val talla: Talla,
    val precio: Double,
    val fecha: LocalDate,
    val estacion: Estacion,
    val estado: Estado,
    val ocasion: Ocasion,
    val comentario: String,
    val material: Material,
    val detalleCuidado: DetalleCuidado
)